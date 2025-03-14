package com.songqi.lottery.domain.strategy.service.draw;

import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.domain.strategy.model.vo.AwardBriefVO;
import com.songqi.lottery.domain.strategy.repository.IStrategyRepository;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:
 */
@Slf4j
public class DrawStrategySupport extends DrawConfig{
    @Resource
    private IStrategyRepository strategyRepository;
    /**
     * 查询策略配置信息
     *
     * @param strategyId 策略ID
     * @return 策略配置信息
     */
    protected StrategyRich queryStrategyRich(Long strategyId){
        return strategyRepository.queryStrategyRich(strategyId);
    }
    /**
     * 查询奖品详情信息
     *
     * @param awardId 奖品ID
     * @return 中奖详情
     */
    protected AwardBriefVO queryAwardInfoByAwardId(String awardId){
        return strategyRepository.queryAwardInfo(awardId);
    }
}
