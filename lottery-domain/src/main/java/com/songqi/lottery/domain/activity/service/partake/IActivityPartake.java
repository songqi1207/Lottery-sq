package com.songqi.lottery.domain.activity.service.partake;

import com.songqi.lottery.common.Result;
import com.songqi.lottery.domain.activity.model.req.PartakeReq;
import com.songqi.lottery.domain.activity.model.res.PartakeResult;
import com.songqi.lottery.domain.activity.model.vo.DrawOrderVO;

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

    /**
     * 保存奖品单
     * @param drawOrder 奖品单
     * @return          保存结果
     */
    Result recordDrawOrder(DrawOrderVO drawOrder);

}
