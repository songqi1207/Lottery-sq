package com.songqi.lottery.domain.activity.service.deploy.impl;

import com.alibaba.fastjson.JSON;
import com.songqi.lottery.domain.activity.model.aggregates.ActivityConfigRich;
import com.songqi.lottery.domain.activity.model.req.ActivityConfigReq;
import com.songqi.lottery.domain.activity.model.vo.ActivityVO;
import com.songqi.lottery.domain.activity.model.vo.AwardVO;
import com.songqi.lottery.domain.activity.model.vo.StrategyDetailVO;
import com.songqi.lottery.domain.activity.model.vo.StrategyVO;
import com.songqi.lottery.domain.activity.repository.IActivityRepository;
import com.songqi.lottery.domain.activity.service.deploy.IActivityDeploy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 部署活动配置服务
 */
@Slf4j
@Service
public class ActivityDeployImpl implements IActivityDeploy {
    @Resource
    private IActivityRepository activityRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void createActivity(ActivityConfigReq req) {
        ActivityConfigRich activityConfigRich = req.getActivityConfigRich();
        log.info("创建活动配置开始，activityId：{}", req.getActivityId());

        try {
            //1. 添加活动配置
            ActivityVO activity = activityConfigRich.getActivity();
            activityRepository.addActivity(activity);
            //2. 添加奖品配置
            List<AwardVO> awardList = activityConfigRich.getAwardList();
            activityRepository.addAward(awardList);
            //3. 添加策略配置
            StrategyVO strategy = activityConfigRich.getStrategy();
            activityRepository.addStrategy(strategy);
            //4. 添加策略明细配置
            List<StrategyDetailVO> strategyDetailList = strategy.getStrategyDetailList();
            activityRepository.addStrategyDetailList(strategyDetailList);
            log.info("创建活动配置完成，activityId：{}", req.getActivityId());
        } catch (DuplicateKeyException e) {
            log.error("创建活动配置失败，唯一索引冲突 activityId：{} reqJson：{}", req.getActivityId(), JSON.toJSONString(req), e);
            throw e;
        }
    }

    @Override
    public void updateActivity(ActivityConfigReq req) {
        //todo
    }

    @Override
    public List<ActivityVO> scanToDoActivityList(Long id) {
        return activityRepository.scanToDoActivityList(id);
    }
}
