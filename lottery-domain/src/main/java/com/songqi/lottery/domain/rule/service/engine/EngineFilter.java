package com.songqi.lottery.domain.rule.service.engine;

import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.model.res.EngineResult;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则过滤器引擎
 */
public interface EngineFilter {
    /**
     * 规则过滤器接口
     *
     * @param matter      规则决策物料
     * @return            规则决策结果
     */
    EngineResult process(final DecisionMatterReq matter);
}
