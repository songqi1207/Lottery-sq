package com.songqi.lottery.domain.support.ids;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.support.ids.policy.RandomNumeric;
import com.songqi.lottery.domain.support.ids.policy.ShortCode;
import com.songqi.lottery.domain.support.ids.policy.SnowFlake;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 策略模式管理ID生成器
 */
@Configuration
public class IdContext {
    /**\
     * 创建 ID 生成策略对象，属于策略设计模式的使用方式
     * @param randomNumeric  随机算法，短码，大量，全局唯一需要自己保证
     * @param shortCode      日期算法，短码，少量，全局唯一需要自己保证
     * @param snowFlake      雪花算法，长码，大量
     * @return
     */
    @Bean
    public Map<Constants.Ids, IIdGenerator> idGenerator(RandomNumeric randomNumeric, ShortCode shortCode, SnowFlake snowFlake){
        Map<Constants.Ids, IIdGenerator> idGeneratorMap = new ConcurrentHashMap<>();
        idGeneratorMap.put(Constants.Ids.RandomNumeric,randomNumeric);
        idGeneratorMap.put(Constants.Ids.ShortCode,shortCode);
        idGeneratorMap.put(Constants.Ids.SnowFlake,snowFlake);
        return idGeneratorMap;
    }
}
