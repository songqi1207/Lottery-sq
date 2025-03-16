package com.songqi.lottery.domain.award.service.goods;

import com.songqi.lottery.domain.award.repository.IOrderRepository;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 配送货物基础共用类
 */
@Slf4j
public abstract class BaseDistribution {

    /**
     * 更新奖品发放状态
     *
     * @param uId 用户ID
     * @param orderId 订单ID
     * @param awardId 奖品ID
     * @param awardState 奖品状态
     * @param awardStateInfo 奖品状态详细
     */
    @Resource
    private IOrderRepository awardRepository;

    protected void updateUserAwardState(String uId, Long orderId, String awardId, Integer grantState) {
        awardRepository.updateUserAwardState(uId, orderId, awardId, grantState);
    }
}
