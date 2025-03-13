package com.songqi.lottery.domain.strategy.repository.impl;

import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.domain.strategy.repository.IStrategyRepository;
import com.songqi.lottery.infrastructure.dao.IAwardDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDetailDao;
import com.songqi.lottery.infrastructure.po.Award;
import com.songqi.lottery.infrastructure.po.Strategy;
import com.songqi.lottery.infrastructure.po.StrategyDetail;

import javax.annotation.Resource;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略仓库的实现
 */
public class StrategyRepository implements IStrategyRepository {

    @Resource
    private IStrategyDao strategyDao;
    @Resource
    private IStrategyDetailDao strategyDetailDao;
    @Resource
    private IAwardDao awardDao;

    /**
     * 根据策略ID查询策略信息
     * @param strategyId
     * @return
     */
    @Override
    public StrategyRich queryStrategyRich(Long strategyId) {
        Strategy strategy = strategyDao.queryStrategy(strategyId);
        List<StrategyDetail> strategyDetails = strategyDetailDao.queryStrategyDetailList(strategyId);
        return new StrategyRich(strategyId,strategy, strategyDetails);
    }

    /**
     * 根据奖品ID查询奖品信息
     * @param awardId
     * @return
     */
    @Override
    public Award queryAwardInfo(String awardId) {
        return awardDao.queryAwardInfo(awardId);
    }
}
