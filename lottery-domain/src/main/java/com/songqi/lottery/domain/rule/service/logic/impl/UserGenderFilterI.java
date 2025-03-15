package com.songqi.lottery.domain.rule.service.logic.impl;

import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.service.logic.BaseILogic;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 用户性别过滤器
 */
public class UserGenderFilterI extends BaseILogic {
    @Override
    public String matterValue(DecisionMatterReq decisionMatter) {
        return decisionMatter.getValMap().get("gender").toString();
    }
}
