package com.songqi.lottery.domain.strategy.repository;

import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.infrastructure.po.Award;
import com.songqi.lottery.infrastructure.po.Strategy;

import java.util.List;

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
    Strategy queryStrategy(Long strategyId);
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

    /**
     * 查询库存不足的奖品列表
     * @param strategyId
     * @return
     */
    List<String> queryNoStockStrategyAwardList(Long strategyId);

    /**
     * 扣减库存
     * @param strategyId 策略ID
     * @param awardId    奖品ID
     * @return           扣减结果
     */
    boolean deductStock(Long strategyId, String awardId);
}
