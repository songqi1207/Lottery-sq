package com.songqi.lottery.rpc;

import com.songqi.lottery.rpc.req.ActivityReq;
import com.songqi.lottery.rpc.res.ActivityRes;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:
 */
public interface IActivityBooth {
    ActivityRes queryActivityById(ActivityReq req);
}
