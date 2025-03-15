package com.songqi.lottery.infrastructure.reposity;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.rule.model.aggregates.TreeRuleRich;
import com.songqi.lottery.domain.rule.model.vo.TreeNodeLineVO;
import com.songqi.lottery.domain.rule.model.vo.TreeNodeVO;
import com.songqi.lottery.domain.rule.model.vo.TreeRootVO;
import com.songqi.lottery.domain.rule.repository.IRuleRepository;
import com.songqi.lottery.infrastructure.dao.IRuleTreeDao;
import com.songqi.lottery.infrastructure.dao.IRuleTreeNodeDao;
import com.songqi.lottery.infrastructure.dao.IRuleTreeNodeLineDao;
import com.songqi.lottery.infrastructure.po.RuleTree;
import com.songqi.lottery.infrastructure.po.RuleTreeNode;
import com.songqi.lottery.infrastructure.po.RuleTreeNodeLine;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则信息仓储服务
 */
@Repository
public class RuleRepository implements IRuleRepository {
    @Resource
    private IRuleTreeDao ruleTreeDao;
    @Resource
    private IRuleTreeNodeDao ruleTreeNodeDao;
    @Resource
    private IRuleTreeNodeLineDao ruleTreeNodeLineDao;


    /**
     * 根据树ID查询并组装一棵规则树的相关信息，包括树的根节点、所有子节点以及节点之间的连接线信息
     * @param treeId    决策树ID
     * @return
     */
    @Override
    public TreeRuleRich queryTreeRuleRich(Long treeId) {

        //1. 创建TreeRootVO对象并设置其属性
        RuleTree ruleTree = ruleTreeDao.queryRuleTreeByTreeId(treeId);
        TreeRootVO treeRoot = new TreeRootVO();
        treeRoot.setTreeId(ruleTree.getId()); // 设置树ID
        treeRoot.setTreeName(ruleTree.getTreeName()); // 设置树名称
        treeRoot.setTreeRootNodeId(ruleTree.getTreeRootNodeId()); // 设置树根节点ID

        //2. 树节点->树连接线
        //2.1 存储树节点的信息
        Map<Long, TreeNodeVO> treeNodeMap = new HashMap<>();
        List<RuleTreeNode> ruleTreeNodeList = ruleTreeNodeDao.queryRuleTreeNodeList(treeId);// 从数据库中查询所有与treeId相关的RuleTreeNode对象

        //2.2 存储树连接线的信息
        for (RuleTreeNode ruleTreeNode : ruleTreeNodeList) {
            //2.2.1 存储该节点的所有连接线信息。
            List<TreeNodeLineVO> treeNodeLineInfoList = new ArrayList<>();
            /* 检查当前节点的类型是否为STEM（主节点）*/
            if(Constants.NodeType.STEM.equals(ruleTreeNode.getNodeType())){

                RuleTreeNodeLine ruleTreeNodeLine = new RuleTreeNodeLine();
                ruleTreeNodeLine.setTreeId(treeId);
                ruleTreeNodeLine.setNodeIdFrom(ruleTreeNode.getId());
                /* 查询所有从当前节点出发的连接线 */
                List<RuleTreeNodeLine> ruleTreeNodeLines = ruleTreeNodeLineDao.queryRuleTreeNodeLineList(ruleTreeNodeLine);
                for (RuleTreeNodeLine line : ruleTreeNodeLines) {
                    TreeNodeLineVO treeNodeLineVO = new TreeNodeLineVO();
                    treeNodeLineVO.setNodeIdTo(line.getNodeIdTo());
                    treeNodeLineVO.setNodeIdTo(line.getNodeIdTo());
                    treeNodeLineVO.setRuleLimitType(line.getRuleLimitType());
                    treeNodeLineVO.setRuleLimitValue(line.getRuleLimitValue());
                    treeNodeLineInfoList.add(treeNodeLineVO);
                }
            }

            TreeNodeVO treeNodeVO = new TreeNodeVO();
            treeNodeVO.setTreeId(ruleTreeNode.getTreeId());
            treeNodeVO.setTreeNodeId(ruleTreeNode.getId());
            treeNodeVO.setNodeType(ruleTreeNode.getNodeType());
            treeNodeVO.setNodeValue(ruleTreeNode.getNodeValue());
            treeNodeVO.setRuleKey(ruleTreeNode.getRuleKey());
            treeNodeVO.setRuleDesc(ruleTreeNode.getRuleDesc());
            treeNodeVO.setTreeNodeLineInfoList(treeNodeLineInfoList);

            treeNodeMap.put(ruleTreeNode.getId(), treeNodeVO);
        }

        //2.3 组装树节点和树连接线
        TreeRuleRich treeRuleRich = new TreeRuleRich();
        treeRuleRich.setTreeRoot(treeRoot);
        treeRuleRich.setTreeNodeMap(treeNodeMap);

        return treeRuleRich;
    }
}
