package com.songqi.lottery.domain.rule.service.logic.impl;

import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.service.logic.BaseILogic;
import org.springframework.stereotype.Component;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 用户性别过滤器
 */
@Component
public class UserGenderFilter extends BaseILogic {
    @Override
    public String matterValue(DecisionMatterReq decisionMatter) {
        return decisionMatter.getValMap().get("gender").toString();
    }
}
