package com.songqi.lottery.test;

import com.songqi.lottery.infrastructure.dao.IActivityDao;
import com.songqi.lottery.test.dao.ActivityDaoTest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:测试
 */

@RunWith(SpringRunner.class)
@SpringBootTest

public class SpringRunnerTest {

    @Test
    public void test(){
        System.out.println("hello world");
    }
}
