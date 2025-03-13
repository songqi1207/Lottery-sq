package com.songqi.lottery.test;

import com.alibaba.fastjson.JSON;
import com.songqi.lottery.domain.strategy.model.req.DrawReq;
import com.songqi.lottery.domain.strategy.service.draw.IDrawExec;
import com.songqi.lottery.infrastructure.dao.IActivityDao;
import com.songqi.lottery.infrastructure.dao.IAwardDao;
import com.songqi.lottery.infrastructure.po.Activity;
import com.songqi.lottery.infrastructure.po.Award;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.Date;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:测试
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest

public class SpringRunnerTest {

    @Resource
    private IActivityDao activityDao;

    @Resource
    private IDrawExec drawExec;

    @Resource
    private IAwardDao awardDao;
    @Test
    public void test_queryAwardById() {
        awardDao.queryAwardInfo("1");
        Award award = awardDao.queryAwardInfo("10001");
    }
    @Test
    public void test_drawExec() {
        drawExec.doDrawExec(new DrawReq("小傅哥", 10001L));
        drawExec.doDrawExec(new DrawReq("小佳佳", 10001L));
        drawExec.doDrawExec(new DrawReq("小蜗牛", 10001L));
        drawExec.doDrawExec(new DrawReq("八杯水", 10001L));
    }

    @Test
    public void test_insert() {
        Activity activity = new Activity();
        activity.setActivityId(100001L);
        activity.setActivityName("测试活动");
        activity.setActivityDesc("仅用于插入数据测试");
        activity.setBeginDateTime(new Date());
        activity.setEndDateTime(new Date());
        activity.setStockCount(100);
        activity.setTakeCount(10);
        activity.setState(0);
        activity.setCreator("xiaofuge");
        activityDao.insert(activity);
    }

    @Test
    public void test_select() {
        Activity activity = activityDao.queryActivityById(100001L);
        log.info("测试结果：{}", JSON.toJSONString(activity));
    }
}
