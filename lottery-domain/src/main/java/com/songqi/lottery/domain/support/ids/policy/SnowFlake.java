package com.songqi.lottery.domain.support.ids.policy;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.IdUtil;
import com.songqi.lottery.domain.support.ids.IIdGenerator;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 雪花算法生成
 * 15位雪花算法推荐：https://github.com/yitter/idgenerator/blob/master/Java/source/src/main/java/com/github/yitter/core/SnowWorkerM1.java
 *
 */
@Component
public class SnowFlake implements IIdGenerator {
    private Snowflake snowflake;

    @PostConstruct
    public void init() {
    // 定义一个长整型变量workerId，用于存储工作节点的ID
        long workerId ;
        try{
        // 尝试将本地主机的IPv4地址转换为长整型
            workerId = NetUtil.ipv4ToLong(NetUtil.getLocalhostStr());
        }catch (Exception e){
        // 如果转换过程中发生异常，则使用本地主机名（字符串）的哈希码作为workerId
            workerId = NetUtil.getLocalhostStr().hashCode();
        }
    // 将workerId右移16位并与31进行按位与操作，限制workerId的范围在0到31之间
        workerId = workerId >> 16 & 31;
    // 定义数据中心ID为1
        long dataCenterId = 1L;
    // 使用workerId和dataCenterId创建一个Snowflake算法的ID生成器实例
        snowflake = IdUtil.createSnowflake(workerId, dataCenterId);

    }

    @Override
    public long nextId() {
        return snowflake.nextId();
    }
}
