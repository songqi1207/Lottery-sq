package com.songqi.lottery.infrastructure.reposity;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.activity.model.vo.*;
import com.songqi.lottery.domain.activity.repository.IActivityRepository;
import com.songqi.lottery.infrastructure.dao.IActivityDao;
import com.songqi.lottery.infrastructure.dao.IAwardDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDao;
import com.songqi.lottery.infrastructure.dao.IStrategyDetailDao;
import com.songqi.lottery.infrastructure.po.Activity;
import com.songqi.lottery.infrastructure.po.Award;
import com.songqi.lottery.infrastructure.po.Strategy;
import com.songqi.lottery.infrastructure.po.StrategyDetail;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 活动仓储服务
 */
@Slf4j
@Component
public class ActivityRepository implements IActivityRepository {


    @Resource
    private IActivityDao activityDao;

    @Resource
    private IAwardDao awardDao;

    @Resource
    private IStrategyDao strategyDao;

    @Resource
    private IStrategyDetailDao strategyDetailDao;

    @Override
    public void addActivity(ActivityVO activity) {
        Activity req = new Activity();
        BeanUtils.copyProperties(activity,req);
        activityDao.insert(req);
    }

    @Override
    public void addAward(List<AwardVO> awardList) {
        List<Award> req = awardList.stream()
                .map(awardVO -> {
                    Award award = new Award();
                    BeanUtils.copyProperties(awardVO, award);
                    return award;
                })
                .collect(Collectors.toList());
        awardDao.insertList(req);
    }

    @Override
    public void addStrategy(StrategyVO strategy) {
        Strategy req = new Strategy();
        BeanUtils.copyProperties(strategy,req);
        strategyDao.insert(req);
    }

    @Override
    public void addStrategyDetailList(List<StrategyDetailVO> strategyDetailList) {
        List<StrategyDetail> req = strategyDetailList.stream()
                .map(strategyDetailVO -> {
                    StrategyDetail strategyDetail = new StrategyDetail();
                    BeanUtils.copyProperties(strategyDetailVO, strategyDetail);
                    return strategyDetail;
                })
                .collect(Collectors.toList());
        strategyDetailDao.insertList(req);
    }

    @Override
    public boolean alterStatus(Long activityId, Enum<Constants.ActivityState> beforeState, Enum<Constants.ActivityState> afterState) {
        AlterStateVO alterStateVO = new AlterStateVO(activityId,((Constants.ActivityState) beforeState).getCode(),((Constants.ActivityState) afterState).getCode());
        int cnt = activityDao.alterState(alterStateVO);
        return cnt == 1;
    }

}
