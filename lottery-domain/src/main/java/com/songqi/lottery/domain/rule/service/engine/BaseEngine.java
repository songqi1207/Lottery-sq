package com.songqi.lottery.domain.rule.service.engine;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.rule.model.aggregates.TreeRuleRich;
import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.model.res.EngineResult;
import com.songqi.lottery.domain.rule.model.vo.TreeNodeVO;
import com.songqi.lottery.domain.rule.model.vo.TreeRootVO;
import com.songqi.lottery.domain.rule.service.logic.ILogicFilter;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则引擎基础类
 */
@Slf4j
public class BaseEngine extends EngineConfig implements EngineFilter {

    @Override
    public EngineResult process(DecisionMatterReq matter) {
        throw new RuntimeException("未实现规则引擎服务");
    }

    //通过链路的关系(性别、年龄)在二叉树中寻找果实节点的过程
    protected TreeNodeVO engineDecisionMaker(TreeRuleRich treeRuleRich, DecisionMatterReq matter) {
        TreeRootVO treeRoot = treeRuleRich.getTreeRoot();
        Map<Long, TreeNodeVO> treeNodeMap = treeRuleRich.getTreeNodeMap();

        // 规则树根ID
        Long rootNodeId = treeRoot.getTreeRootNodeId();
        TreeNodeVO treeNodeInfo = treeNodeMap.get(rootNodeId);

        // 节点类型[NodeType]；1子叶、2果实
        while (Constants.NodeType.STEM.equals(treeNodeInfo.getNodeType())) {
            String ruleKey = treeNodeInfo.getRuleKey();
            ILogicFilter logicFilter = logicFilterMap.get(ruleKey);
            String matterValue = logicFilter.matterValue(matter);
            Long nextNode = logicFilter.filter(matterValue, treeNodeInfo.getTreeNodeLineInfoList());
            treeNodeInfo = treeNodeMap.get(nextNode);
            log.info("决策树引擎=>{} userId：{} treeId：{} treeNode：{} ruleKey：{} matterValue：{}", treeRoot.getTreeName(), matter.getUserId(), matter.getTreeId(), treeNodeInfo.getTreeNodeId(), ruleKey, matterValue);
        }

        return treeNodeInfo;
    }

}
