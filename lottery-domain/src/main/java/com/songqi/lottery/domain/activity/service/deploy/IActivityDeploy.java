package com.songqi.lottery.domain.activity.service.deploy;

import com.songqi.lottery.domain.activity.model.req.ActivityConfigReq;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 部署活动配置接口
 */
public interface IActivityDeploy {
    /**
     * 创建活动信息
     *
     * @param req 活动配置信息
     */
    void createActivity(ActivityConfigReq req);

    /**
     * 修改活动信息
     *
     * @param req 活动配置信息
     */
    void updateActivity(ActivityConfigReq req);
}
