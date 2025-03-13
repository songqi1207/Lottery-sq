package com.songqi.lottery.test.dao;

import com.alibaba.fastjson.JSON;
import com.songqi.lottery.infrastructure.dao.IActivityDao;
import com.songqi.lottery.infrastructure.po.Activity;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@RunWith(SpringRunner.class) // 使用 Spring 测试运行器
@SpringBootTest // 加载 Spring 上下文
public class ActivityDaoTest {
    private Logger logger = LoggerFactory.getLogger(ActivityDaoTest.class);

    @Resource
    private IActivityDao activityDao;

    @Test
    public void queryActivityByIdTest() {
        Activity activity = activityDao.queryActivityById(100001L);
        logger.info("测试结果：{}", JSON.toJSONString(activity));

    }
}