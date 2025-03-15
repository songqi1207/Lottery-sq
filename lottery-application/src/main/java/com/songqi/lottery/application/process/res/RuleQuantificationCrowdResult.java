package com.songqi.lottery.application.process.res;

import com.songqi.lottery.common.Result;

/**
 * Date:2025/3/16
 * Author：songqi
 * Description: 规则量化响应结果
 */
public class RuleQuantificationCrowdResult extends Result {

    /** 活动ID */
    private Long activityId;

    public RuleQuantificationCrowdResult(String code, String info) {
        super(code, info);
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

}