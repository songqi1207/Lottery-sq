package com.songqi.lottery.domain.support.ids.policy;

import com.songqi.lottery.domain.support.ids.IIdGenerator;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Random;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 短码生成策略，仅支持很小的调用量，用于生成活动配置类编号，保证全局唯一
 */
@Component
public class ShortCode implements IIdGenerator {
    @Override
    public long nextId() {
        Calendar instance = Calendar.getInstance();
        int year = instance.get(Calendar.YEAR);
        int week = instance.get(Calendar.WEEK_OF_YEAR);
        int day = instance.get(Calendar.DAY_OF_MONTH);
        int hour = instance.get(Calendar.HOUR_OF_DAY);
        //打乱排序
        StringBuilder id = new StringBuilder();
        id.append(year - 2020);
        id.append(hour);
        id.append(String.format("%02d", week));
        id.append(day);
        id.append(String.format("%03d",new Random().nextInt(1000)));

        return Long.parseLong(id.toString());
    }
}
