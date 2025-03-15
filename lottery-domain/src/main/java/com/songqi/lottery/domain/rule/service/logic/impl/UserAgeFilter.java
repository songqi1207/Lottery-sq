package com.songqi.lottery.domain.rule.service.logic.impl;

import com.songqi.lottery.domain.rule.model.req.DecisionMatterReq;
import com.songqi.lottery.domain.rule.service.logic.BaseILogic;
import org.springframework.stereotype.Component;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 年龄规则
 */
@Component
public class UserAgeFilter extends BaseILogic {
    @Override
    public String matterValue(DecisionMatterReq decisionMatter) {
        return decisionMatter.getValMap().get("age").toString();
    }
}
