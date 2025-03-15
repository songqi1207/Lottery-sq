package com.songqi.lottery.infrastructure.reposity;

import com.songqi.lottery.domain.activity.model.vo.StrategyDetailVO;
import com.songqi.lottery.domain.activity.model.vo.StrategyVO;
import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.domain.strategy.model.vo.AwardBriefVO;
import com.songqi.lottery.domain.strategy.repository.IStrategyRepository;
import com.songqi.lottery.infrastructure.dao.IAwardDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDetailDao;
import com.songqi.lottery.infrastructure.po.Award;
import com.songqi.lottery.infrastructure.po.Strategy;
import com.songqi.lottery.infrastructure.po.StrategyDetail;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略仓库的实现
 */
@Repository
public class StrategyRepository implements IStrategyRepository {

    @Resource
    private IStrategyDao strategyDao;
    @Resource
    private IStrategyDetailDao strategyDetailDao;
    @Resource
    private IAwardDao awardDao;

//    @Override
//    public StrategyVO queryStrategy(Long strategyId) {
//
//        return strategyDao.queryStrategy(strategyId);
//    }

    /**
     * 根据策略ID查询策略信息
     * @param strategyId
     * @return
     */
    @Override
    public StrategyRich queryStrategyRich(Long strategyId) {
        Strategy strategy = strategyDao.queryStrategy(strategyId);
        List<StrategyDetail> strategyDetails = strategyDetailDao.queryStrategyDetailList(strategyId);
        StrategyVO strategyVO = new StrategyVO();
        BeanUtils.copyProperties(strategy,strategyVO);
        List<StrategyDetailVO> strategyDetailList = new ArrayList<>();
        for(StrategyDetail strategyDetail : strategyDetails){
            StrategyDetailVO strategyDetailVO = new StrategyDetailVO();
            BeanUtils.copyProperties(strategyDetail,strategyDetailVO);
            strategyDetailList.add(strategyDetailVO);
        }
        return new StrategyRich(strategyId,strategyVO, strategyDetailList);
    }

    /**
     * 根据奖品ID查询奖品信息
     * @param awardId
     * @return
     */
    @Override
    public AwardBriefVO queryAwardInfo(String awardId) {
        Award award = awardDao.queryAwardInfo(awardId);
        AwardBriefVO awardBriefVO = new AwardBriefVO();
        BeanUtils.copyProperties(award,awardBriefVO);
        return awardBriefVO;
    }

    /**
     * 查询库存不足的奖品列表
     * @param strategyId
     * @return
     */
    @Override
    public List<String> queryNoStockStrategyAwardList(Long strategyId) {
        return strategyDetailDao.queryNoStockStrategyAwardList(strategyId);
    }

    /**
     * 扣减库存
     * @param strategyId 策略ID
     * @param awardId    奖品ID
     * @return           扣减结果
     */
    @Override
    public boolean deductStock(Long strategyId, String awardId) {
        StrategyDetail strategyDetail = StrategyDetail.builder()
                .strategyId(strategyId)
                .awardId(awardId)
                .build();
        //更新库存则返回值就是1
        int cnt = strategyDetailDao.deductStock(strategyDetail);
        return cnt == 1;
    }
}
