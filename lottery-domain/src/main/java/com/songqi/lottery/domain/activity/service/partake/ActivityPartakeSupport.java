package com.songqi.lottery.domain.activity.service.partake;

import com.songqi.lottery.domain.activity.model.req.PartakeReq;
import com.songqi.lottery.domain.activity.model.vo.ActivityBillVO;
import com.songqi.lottery.domain.activity.repository.IActivityRepository;

import javax.annotation.Resource;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 活动领取模操作，一些通用的数据服务
 */
public class ActivityPartakeSupport {
    @Resource
    protected IActivityRepository activityRepository;
    protected ActivityBillVO queryActivityBill(PartakeReq req){
        return activityRepository.queryActivityBill(req);
    }
}
