package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.infrastructure.po.StrategyDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略细节DAO层
 */
@Mapper
public interface IStrategyDetailDao {
    List<StrategyDetail> queryStrategyDetailList(Long strategyId);

    List<String> queryNoStockStrategyAwardList(Long strategyId);

    int deductStock(StrategyDetail strategyDetail);
}
