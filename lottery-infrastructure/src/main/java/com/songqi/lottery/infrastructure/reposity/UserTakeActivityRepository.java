package com.songqi.lottery.infrastructure.reposity;

import com.songqi.lottery.domain.activity.repository.IUserTakeActivityRepository;
import com.songqi.lottery.infrastructure.dao.IUserTakeActivityCountDao;
import com.songqi.lottery.infrastructure.dao.IUserTakeActivityDao;
import com.songqi.lottery.infrastructure.po.UserTakeActivity;
import com.songqi.lottery.infrastructure.po.UserTakeActivityCount;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 用户参与活动仓储
 */
@Component
public class UserTakeActivityRepository implements IUserTakeActivityRepository {

    @Resource
    private IUserTakeActivityCountDao userTakeActivityCountDao;

    @Resource
    private IUserTakeActivityDao userTakeActivityDao;

    @Override
    public int subtractionLeftCount(Long activityId, String activityName, Integer takeCount, Integer userTakeLeftCount, String uId) {
        if (null == userTakeLeftCount) {
            UserTakeActivityCount userTakeActivityCount = new UserTakeActivityCount();
            userTakeActivityCount.setuId(uId);
            userTakeActivityCount.setActivityId(activityId);
            userTakeActivityCount.setTotalCount(takeCount);
            userTakeActivityCount.setLeftCount(takeCount - 1);
            userTakeActivityCountDao.insert(userTakeActivityCount);
            return 1;
        } else {
            UserTakeActivityCount userTakeActivityCount = new UserTakeActivityCount();
            userTakeActivityCount.setuId(uId);
            userTakeActivityCount.setActivityId(activityId);
            int count = userTakeActivityCountDao.updateLeftCount(userTakeActivityCount);
            return count;
        }
    }

    @Override
    public void takeActivity(Long activityId, String activityName, Long strategyId, Integer takeCount, Integer userTakeLeftCount, String uId, Date takeDate, Long takeId) {

        // 1. 创建 UserTakeActivity 对象
        UserTakeActivity userTakeActivity = UserTakeActivity.builder()
                .uId(uId)
                .takeId(takeId)
                .activityId(activityId)
                .activityName(activityName)
                .takeDate(takeDate)
                .build();

        // 2. 设置用户领取次数
        if(userTakeLeftCount == null){
            userTakeActivity.setTakeCount(1);
        }else{
            userTakeActivity.setTakeCount(takeCount - userTakeLeftCount + 1);
        }

        // 3. 生成唯一标识符
//        userTakeActivity
        String uuid = uId + '_' + activityId + '_' + userTakeActivity.getTakeCount();
        userTakeActivity.setUuid(uuid);

        // 4. 插入记录
        userTakeActivityDao.insert(userTakeActivity);
    }
}
