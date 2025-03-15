package com.songqi.lottery.rpc;

import com.songqi.lottery.rpc.req.DrawReq;
import com.songqi.lottery.rpc.req.QuantificationDrawReq;
import com.songqi.lottery.rpc.res.DrawRes;

/**
 * Date:2025/3/16
 * Author：songqi
 * Description: 抽奖活动展台接口
 */
public interface ILotteryActivityBooth {

    /**
     * 指定活动抽奖
     * @param drawReq 请求参数
     * @return        抽奖结果
     */
    DrawRes doDraw(DrawReq drawReq);

    /**
     * 量化人群抽奖
     * @param quantificationDrawReq 请求参数
     * @return                      抽奖结果
     */
    DrawRes doQuantificationDraw(QuantificationDrawReq quantificationDrawReq);

}
