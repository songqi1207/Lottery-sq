package com.songqi.lottery.domain.strategy.service.draw;

import com.songqi.lottery.domain.strategy.model.vo.AwardRateVO;
import com.songqi.lottery.domain.strategy.service.algorithm.IDrawAlgorithm;
import com.songqi.lottery.infrastructure.po.StrategyDetail;

import java.util.ArrayList;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 抽象抽奖过程，模板模式
 */
public abstract class BaseDraw extends DrawConfig implements IDrawExec{

    public void checkAndInitRateData(Long strategyId, Integer strategyMode, List<StrategyDetail> strategyDetailList){

        //1. 检查策略模式是否为单向概率
        if(strategyMode == 1)return;

        //2. 获取算法实现方式
        IDrawAlgorithm drawAlgorithm = drawAlgorithmMap.get(strategyMode);

        //3. 检查是否存在已经抽奖过的数据
        boolean existRateTuple = drawAlgorithm.isExistRateTuple(strategyId);
        if(existRateTuple)return;

        //4. 转换策略详情为抽奖率信息列表
        List<AwardRateVO> awardRateVOList = new ArrayList<>(strategyDetailList.size());
        for(StrategyDetail strategyDetail : strategyDetailList){
            awardRateVOList.add(new AwardRateVO(strategyDetail.getAwardId(),strategyDetail.getAwardRate()));
        }

        //5. 初始化抽奖率数据
        drawAlgorithm.initRateTuple(strategyId,strategyMode, awardRateVOList);
    }
}
