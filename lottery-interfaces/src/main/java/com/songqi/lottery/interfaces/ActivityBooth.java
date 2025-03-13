package com.songqi.lottery.interfaces;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.common.Result;
import com.songqi.lottery.infrastructure.dao.IActivityDao;
import com.songqi.lottery.infrastructure.po.Activity;
import com.songqi.lottery.rpc.IActivityBooth;
import com.songqi.lottery.rpc.dto.ActivityDto;
import com.songqi.lottery.rpc.req.ActivityReq;
import com.songqi.lottery.rpc.res.ActivityRes;
import org.apache.dubbo.config.annotation.Service;

import javax.annotation.Resource;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:活动展台
 */
@Service
public class ActivityBooth implements IActivityBooth {

    @Resource
    private IActivityDao activityDao;

    @Override
    public ActivityRes queryActivityById(ActivityReq req) {
        Activity activity = activityDao.queryActivityById(req.getActivityId());
        ActivityDto activityDto = ActivityDto.builder()
                .activityId(activity.getActivityId())
                .activityName(activity.getActivityName())
                .activityDesc(activity.getActivityDesc())
                .beginDateTime(activity.getBeginDateTime())
                .endDateTime(activity.getEndDateTime())
                .stockCount(activity.getStockCount())
                .takeCount(activity.getTakeCount())
                .build();
        return new ActivityRes(new Result(Constants.ResponseCode.SUCCESS.getCode(), Constants.ResponseCode.SUCCESS.getInfo()), activityDto);
    }
}
