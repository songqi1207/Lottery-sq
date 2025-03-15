package com.songqi.lottery.domain.strategy.service.draw;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.activity.model.vo.StrategyDetailVO;
import com.songqi.lottery.domain.activity.model.vo.StrategyVO;
import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.domain.strategy.model.req.DrawReq;
import com.songqi.lottery.domain.strategy.model.res.DrawResult;
import com.songqi.lottery.domain.strategy.model.vo.AwardBriefVO;
import com.songqi.lottery.domain.strategy.model.vo.AwardRateVO;
import com.songqi.lottery.domain.strategy.model.vo.DrawAwardVO;
import com.songqi.lottery.domain.strategy.service.algorithm.IDrawAlgorithm;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 抽象抽奖过程，模板模式
 */
@Slf4j
public abstract class BaseDraw extends DrawStrategySupport implements IDrawExec{

    @Override
    public DrawResult doDrawExec(DrawReq req) {
        log.info("执行抽奖策略开始，strategyId：{}",req.getStrategyId());

        //1. 获取抽奖策略配置数据
        Long strategyId = req.getStrategyId();
        StrategyRich strategyRich = super.queryStrategyRich(strategyId);
        StrategyVO strategy = strategyRich.getStrategy();

        List<StrategyDetailVO> strategyDetailList = strategyRich.getStrategyDetailList();

        //2. 校验和初始化数据
        Integer strategyMode = strategy.getStrategyMode();
        this.checkAndInitRateData(strategyId, strategyMode, strategyDetailList);

        //3. 获取不在抽奖范围内的列表，包括：奖品库存为空、风控策略、临时调整等
        List<String> excludeAwardIds = this.queryExcludeAwardIds(strategyId);

        //4. 根据策略方式抽奖
        IDrawAlgorithm drawAlgorithm = drawAlgorithmMap.get(strategyMode);
        String awardId = this.drawAlgorithm(strategyId, drawAlgorithm, excludeAwardIds);

//        //5. 获取奖品信息
//        Award award = super.queryAwardInfoByAwardId(awardId);
        String uId = req.getuId();
//        String awardName = award.getAwardName();
//        log.info("抽奖成功，中奖用户：{} 奖品ID：{} 奖品名称：{}", uId, awardId, awardName);
        //5. 返回结果
        return buildDrawResult(uId, strategyId, awardId, strategy);

    }


    /**
     * 校验抽奖策略是否已经初始化到内存
     *
     * @param strategyId         抽奖策略ID
     * @param strategyMode       抽奖策略模式
     * @param strategyDetailList 抽奖策略详情
     */
    public void checkAndInitRateData(Long strategyId, Integer strategyMode, List<StrategyDetailVO> strategyDetailList){

        //1. 检查策略模式是否为单向概率
        if(strategyMode == Constants.StrategyMode.SINGLE.getCode())return;

        //2. 获取算法实现方式
        IDrawAlgorithm drawAlgorithm = drawAlgorithmMap.get(strategyMode);

        //3. 检查是否存在已经抽奖过的数据
        boolean existRateTuple = drawAlgorithm.isExistRateTuple(strategyId);
        if(existRateTuple)return;

        //4. 转换策略详情为抽奖率信息列表
        List<AwardRateVO> awardRateVOList = new ArrayList<>(strategyDetailList.size());
        for(StrategyDetailVO strategyDetail : strategyDetailList){
            awardRateVOList.add(new AwardRateVO(strategyDetail.getAwardId(),strategyDetail.getAwardRate()));
        }

        //5. 初始化抽奖率数据
        drawAlgorithm.initRateTuple(strategyId,strategyMode, awardRateVOList);
    }
    /**
     * 获取不在抽奖范围内的列表，包括：奖品库存为空、风控策略、临时调整等，这类数据是含有业务逻辑的，所以需要由具体的实现方决定
     *
     * @param strategyId 策略ID
     * @return 排除的奖品ID集合
     */
    protected abstract List<String> queryExcludeAwardIds(Long strategyId);

    /**
     * 执行抽奖算法
     *
     * @param strategyId      策略ID
     * @param drawAlgorithm   抽奖算法模型
     * @param excludeAwardIds 排除的抽奖ID集合
     * @return 中奖奖品ID
     */
    protected abstract String drawAlgorithm(Long strategyId, IDrawAlgorithm drawAlgorithm, List<String> excludeAwardIds);

    /**
     * 校验抽奖策略是否已经初始化到内存
     *
     * @param strategyId         抽奖策略ID
     * @param strategyMode       抽奖策略模式
     * @param strategyDetailList 抽奖策略详情
     */
    /**
     * 包装抽奖结果
     *
     * @param uId        用户ID
     * @param strategyId 策略ID
     * @param awardId    奖品ID，null 情况：并发抽奖情况下，库存临界值1 -> 0，会有用户中奖结果为 null
     * @return 中奖结果
     */
    private DrawResult buildDrawResult(String uId, Long strategyId, String awardId,StrategyVO strategy) {
        if (awardId == null) {
            log.info("执行策略抽奖完成【未中奖】，用户：{} 策略ID：{}", uId, strategyId);
            return new DrawResult(uId, strategyId, Constants.DrawState.FAIL.getCode());
        }

        AwardBriefVO award = super.queryAwardInfoByAwardId(awardId);
        DrawAwardVO drawAwardVO = new DrawAwardVO(uId, award.getAwardId(), award.getAwardType(), award.getAwardName(), award.getAwardContent());
        drawAwardVO.setStrategyMode(strategy.getStrategyMode());
        drawAwardVO.getGrantType();
        drawAwardVO.getGrantDate();
        log.info("执行策略抽奖完成【已中奖】，用户：{} 策略ID：{} 奖品ID：{} 奖品名称：{}", uId, strategyId, awardId, award.getAwardName());

        return new DrawResult(uId, strategyId, Constants.DrawState.SUCCESS.getCode(), drawAwardVO);
    }
}
