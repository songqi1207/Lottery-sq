package com.songqi.lottery.rpc.req;

import java.io.Serializable;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:活动请求
 */
public class ActivityReq implements Serializable {
    private Long activityId;

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

}
