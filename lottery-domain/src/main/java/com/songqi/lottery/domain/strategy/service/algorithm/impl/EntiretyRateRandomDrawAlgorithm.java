package com.songqi.lottery.domain.strategy.service.algorithm.impl;

import com.songqi.lottery.domain.strategy.model.vo.AwardRateVO;
import com.songqi.lottery.domain.strategy.service.algorithm.BaseAlgorithm;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 必中奖策略抽奖，排掉已经中奖的概率，重新计算中奖范围
 */
@Component("entiretyRateRandomDrawAlgorithm")
public class EntiretyRateRandomDrawAlgorithm extends BaseAlgorithm {
    /**
     * 必抽中
     * @param strategyId
     * @param excludeAwardIds 排除掉已经不能作为抽奖的奖品ID，留给风控和空库存使用
     * @return
     */
    @Override
    public String randomDraw(Long strategyId, List<String> excludeAwardIds) {

        //0.  计算剩余奖品的总概率
        BigDecimal rate = BigDecimal.ZERO;

        //1. 排除掉不在抽奖范围的集合
        List<AwardRateVO> awardRateVOList = new ArrayList<>(); //存储 过滤后的奖品概率列表。
        List<AwardRateVO> awardRateList = awardRateInfoMap.get(strategyId);
        for (AwardRateVO awardRateVO : awardRateList) {
            String awardId = awardRateVO.getAwardId();
            //如果已经进行抽象就排除
            if (excludeAwardIds.contains(awardId)) {
                continue;
            }
            awardRateVOList.add(awardRateVO);
            rate = rate.add(awardRateVO.getAwardRate());
        }

        //2. 提前判断奖品余量
        if(awardRateVOList.size() == 0)return null;
        if(awardRateVOList.size() == 1)return awardRateVOList.get(0).getAwardId();

        //3. 随机数生成
        SecureRandom secureRandom = new SecureRandom();
        int randomVal = secureRandom.nextInt(rate.intValue() + 1);

        //4. 根据随机数获取奖品
        String awardId = null;
        int cur = 0;
        for(AwardRateVO awardRateVO : awardRateVOList){
            //a. 计算当前奖品在剩余奖品中的概率范围值，并将其转换为整数百分比形式。
            int rateVal = awardRateVO
                    .getAwardRate()
                    .divide(rate, 2, BigDecimal.ROUND_UP)
                    .multiply(new BigDecimal(100))
                    .intValue();
            //b. 判断随机数 randomVal 是否落在当前奖品的概率范围内。
            if(randomVal <= (cur + rateVal)){
                awardId = awardRateVO.getAwardId();
                break;
            }
            cur += rateVal;
        }

        //5. 返回中奖结果
        return awardId;
    }
}
