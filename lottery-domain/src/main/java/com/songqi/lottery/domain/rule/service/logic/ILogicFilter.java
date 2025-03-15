package com.songqi.lottery.domain.rule.service.logic;

import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.model.vo.TreeNodeLineVO;

import java.util.List;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则过滤器接口
 */
public interface ILogicFilter {

    /**
     * 逻辑决策器
     * @param matterValue          决策值
     * @param treeNodeLineInfoList 决策节点
     * @return                     下一个节点Id
     */
    Long filter(String matterValue, List<TreeNodeLineVO> treeNodeLineInfoList);

    /**
     * 获取决策值
     *
     * @param decisionMatter 决策物料
     * @return               决策值
     */
    String matterValue(DecisionMatterReq decisionMatter);
}
