package com.songqi.lottery.domain.strategy.service.algorithm.impl;

import com.songqi.lottery.domain.strategy.service.algorithm.BaseAlgorithm;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 单项随机概率抽奖，抽到一个已经排掉的奖品则未中奖
 */
@Component("singleRateRandomDrawAlgorithm")
public class SingleRateRandomDrawAlgorithm extends BaseAlgorithm {


    /**
     * 排除
     * @param strategyId
     * @param excludeAwardIds 排除掉已经不能作为抽奖的奖品ID，留给风控和空库存使用
     * @return
     */
    @Override
    public String randomDraw(Long strategyId, List<String> excludeAwardIds) {
        //1. 获取策略对应的概率元组
        String[] rateTuple = super.rateTupleMap.get(strategyId);

        //2. 随机索引
        int randomVal = new SecureRandom().nextInt(100) + 1;
        int index = super.hashIdx(randomVal);

        /**
         * 3. 如果中奖ID命中排除奖品列表，则返回NULL
         */
        return excludeAwardIds.contains(rateTuple[index]) ? null : rateTuple[index];
    }
}
