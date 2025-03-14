package com.songqi.lottery.domain.strategy.model.aggregates;


import com.songqi.lottery.domain.activity.model.vo.StrategyDetailVO;
import com.songqi.lottery.domain.activity.model.vo.StrategyVO;

import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略聚合信息
 */
public class StrategyRich {
    // 策略ID
    private Long strategyId;
    // 策略配置
    private StrategyVO strategy;
    // 策略明细
    private List<StrategyDetailVO> strategyDetailList;

    public StrategyRich() {
    }

    public StrategyRich(Long strategyId, StrategyVO strategy, List<StrategyDetailVO> strategyDetailList) {
        this.strategyId = strategyId;
        this.strategy = strategy;
        this.strategyDetailList = strategyDetailList;
    }

    public Long getStrategyId() {
        return strategyId;
    }

    public void setStrategyId(Long strategyId) {
        this.strategyId = strategyId;
    }

    public StrategyVO getStrategy() {
        return strategy;
    }

    public void setStrategy(StrategyVO strategy) {
        this.strategy = strategy;
    }

    public List<StrategyDetailVO> getStrategyDetailList() {
        return strategyDetailList;
    }

    public void setStrategyDetailList(List<StrategyDetailVO> strategyDetailList) {
        this.strategyDetailList = strategyDetailList;
    }
}
