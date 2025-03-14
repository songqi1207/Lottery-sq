package com.songqi.lottery.domain.award.service.goods;

import com.songqi.lottery.domain.award.repository.IAwardRepository;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 配送货物基础共用类
 */
@Slf4j
public abstract class BaseDistribution {
    @Resource
    private IAwardRepository awardRepository;

    /**
     * 更新奖品发放状态
     *
     * @param uId 用户ID
     * @param orderId 订单ID
     * @param awardId 奖品ID
     * @param awardState 奖品状态
     * @param awardStateInfo 奖品状态详细
     */
    protected void updateUserAwardState(String uId, String orderId, String awardId, Integer awardState, String awardStateInfo) {
        // TODO 后期添加更新分库分表中，用户个人的抽奖记录表中奖品发奖状态
        log.info("TODO 后期添加更新分库分表中，用户个人的抽奖记录表中奖品发奖状态 uId：{}", uId);
    }
}
