package com.songqi.lottery.domain.rule.service.logic;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.model.vo.TreeNodeLineVO;

import java.util.List;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则基础抽象类
 */
public abstract class BaseILogic implements ILogicFilter {

    @Override
    public Long filter(String matterValue, List<TreeNodeLineVO> treeNodeLineInfoList) {
        for (TreeNodeLineVO nodeLineVO : treeNodeLineInfoList) {
            if(decisionLogic(matterValue, nodeLineVO)){
                return nodeLineVO.getNodeIdTo();
            }
        }
        return Constants.Global.TREE_NULL_NODE;
    }
    /**
     * 获取规则比对值
     * @param decisionMatter 决策物料
     * @return 比对值
     */
    @Override
    public abstract String matterValue(DecisionMatterReq decisionMatter);

    /**
     * 判断是否命中规则
     * @param matterValue          决策值
     * @param nodeLine             节点信息
     * @return                     是否命中
     */
    private boolean decisionLogic(String matterValue, TreeNodeLineVO nodeLine) {
        switch (nodeLine.getRuleLimitType()) {
            case Constants.RuleLimitType.EQUAL:
                return matterValue.equals(nodeLine.getRuleLimitValue());
            case Constants.RuleLimitType.GT:
                return Double.parseDouble(matterValue) > Double.parseDouble(nodeLine.getRuleLimitValue());
            case Constants.RuleLimitType.LT:
                return Double.parseDouble(matterValue) < Double.parseDouble(nodeLine.getRuleLimitValue());
            case Constants.RuleLimitType.GE:
                return Double.parseDouble(matterValue) >= Double.parseDouble(nodeLine.getRuleLimitValue());
            case Constants.RuleLimitType.LE:
                return Double.parseDouble(matterValue) <= Double.parseDouble(nodeLine.getRuleLimitValue());
            default:
                return false;
        }
    }
}
