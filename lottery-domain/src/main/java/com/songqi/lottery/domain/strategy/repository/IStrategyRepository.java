package com.songqi.lottery.domain.strategy.repository;

import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.infrastructure.po.Award;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略数据处理
 */
public interface IStrategyRepository {
    /**
     * 查询策略
     * @param strategyId
     * @return
     */
    StrategyRich queryStrategyRich(Long strategyId);

    /**
     * 查询奖项
     * @param awardId
     * @return
     */
    Award queryAwardInfo(String awardId);
}
