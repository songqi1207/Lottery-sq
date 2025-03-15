package com.songqi.lottery.domain.activity.service.partake;

import com.songqi.lottery.domain.activity.model.req.PartakeReq;
import com.songqi.lottery.domain.activity.model.res.PartakeResult;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 抽奖活动参与接口
 */
public interface IActivityPartake {
    /**
     * 参与活动
     * @param req
     * @return
     */
    PartakeResult doPartake(PartakeReq req);
}
