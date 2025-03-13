package com.songqi.lottery.domain.strategy.service.draw;

import com.songqi.lottery.domain.strategy.model.req.DrawReq;
import com.songqi.lottery.domain.strategy.model.res.DrawResult;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 抽奖执行服务接口
 */
public interface IDrawExec {

    DrawResult doDrawExec(DrawReq req);
}
