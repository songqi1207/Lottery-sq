package com.songqi.lottery.domain.strategy.service.algorithm;

import com.songqi.lottery.domain.strategy.model.vo.AwardRateVO;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:共用的算法逻辑
 */
@Slf4j
public abstract class BaseAlgorithm implements IDrawAlgorithm{

    /**
     * 1.斐波那契散列增量
     * 逻辑：黄金分割点：(√5 - 1) / 2 = 0.6180339887
     * Math.pow(2, 32) * 0.6180339887 = 0x61c88647
     */
    private final int HASH_INCREMENT = 0x61c88647;

    /**
     * 2.数组初始化长度 128，保证数据填充时不发生碰撞的最小初始化值
     */
    private final int RATE_TUPLE_LENGTH = 128;

    /**
     * 3.存放概率与奖品对应的散列结果，strategyId -> rateTuple
     */
    protected Map<Long, String[]> rateTupleMap = new ConcurrentHashMap<>();

    /**
     * 4.奖品区间概率值，strategyId -> [awardId->begin、awardId->end]
     */
    protected Map<Long, List<AwardRateVO>> awardRateInfoMap = new ConcurrentHashMap<>();

    @Override
    public void initRateTuple(Long strategyId, Integer strategyMode, List<AwardRateVO> rateTupleList) {
        //1.保存奖品概率信息
        awardRateInfoMap.put(strategyId, rateTupleList);
        //2.初始化概率数组
        String[] rateTuple = rateTupleMap.computeIfAbsent(strategyId, k -> new String[RATE_TUPLE_LENGTH]);
        //3.填充概率数组

        int offset = 0; //表示当前奖品概率范围的起始位置。
        for (AwardRateVO rateTupleVO : rateTupleList) {
            int rateVal = rateTupleVO.getAwardRate().multiply(new BigDecimal(100)).intValue();
            for (int i = offset + 1; i <= rateVal + offset; i++) {
                rateTuple[hashIdx(i)] = rateTupleVO.getAwardId();
            }
            //填充完一个奖品的概率范围后，cursorVal 会更新为下一个奖品的起始位置。
            offset += rateVal;
        }
    }

    /**
     * 根据策略ID判断是否已经初始化概率
     * @param strategyId
     * @return
     */
    @Override
    public boolean isExistRateTuple(Long strategyId) {
        return rateTupleMap.containsKey(strategyId);
    }
    /**
     * 斐波那契（Fibonacci）散列法，计算哈希索引下标值
     * @param val 值
     * @return 索引
     */
    protected int hashIdx(int val) {
        int hashCode = val * HASH_INCREMENT + HASH_INCREMENT;
        return hashCode & (RATE_TUPLE_LENGTH - 1);
    }

    /**
     * 生成百位随机抽奖码
     *
     * @return 随机值
     */
    protected int generateSecureRandomIntCode(int bound) {
        return new SecureRandom().nextInt(bound) + 1;
    }


}
