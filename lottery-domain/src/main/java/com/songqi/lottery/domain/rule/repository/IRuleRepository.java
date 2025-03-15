package com.songqi.lottery.domain.rule.repository;

import com.songqi.lottery.domain.rule.model.aggregates.TreeRuleRich;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description:  规则信息仓储服务接口
 */
public interface IRuleRepository {
    /**
     * 查询规则决策树配置
     *
     * @param treeId    决策树ID
     * @return          决策树配置
     */
    TreeRuleRich queryTreeRuleRich(Long treeId);
}
