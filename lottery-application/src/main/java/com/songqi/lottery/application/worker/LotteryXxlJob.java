package com.songqi.lottery.application.worker;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.common.Result;
import com.songqi.lottery.domain.activity.model.vo.ActivityVO;
import com.songqi.lottery.domain.activity.service.deploy.IActivityDeploy;
import com.songqi.lottery.domain.activity.service.stataflow.IStateHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * Date:2025/3/16
 * Author：songqi
 * Description: 抽奖业务，任务配置
 */
@Slf4j
@Component
public class LotteryXxlJob {

    @Resource
    private IActivityDeploy activityDeploy;

    @Resource
    private IStateHandler stateHandler;

    @XxlJob("lotteryActivityStateJobHandler")
    public void lotteryActivityStateJobHandler() throws Exception{
        log.info("活动开启");

        List<ActivityVO> activityVOList = activityDeploy.scanToDoActivityList(0L);
        if(activityVOList.isEmpty()){
            log.info("没有需要开启的活动");
            return;
        }

        while(!activityVOList.isEmpty()){
            for(ActivityVO activityVO:activityVOList){
                Integer state = activityVO.getState();
                switch (state){
                    // 活动状态为审核通过，在临近活动开启时间前，审核活动为活动中。在使用活动的时候，需要依照活动状态核时间两个字段进行判断和使用。
                    case 4:
                        Result passResult = stateHandler.doing(activityVO.getActivityId(), Constants.ActivityState.PASS);
                        log.info("活动{}已开启",activityVO.getActivityName());
                        break;
                    //扫描时间已过期的活动，从活动中状态变更为关闭状态【这里也可以细化为2个任务来处理，也可以把时间判断放到数据库中操作】
                    case 5:
                        if(activityVO.getEndDateTime().before(new Date())){
                            Result closeResult = stateHandler.close(activityVO.getId(), Constants.ActivityState.CLOSE);
                            log.info("活动{}已关闭",activityVO.getActivityName());
                        }
                        break;
                    default:
                        break;
                }
            }
            ActivityVO activityVO = activityVOList.get(activityVOList.size() - 1);
            activityVOList = activityDeploy.scanToDoActivityList(activityVO.getId());
        }
        log.info("扫描活动结束");
    }
}
