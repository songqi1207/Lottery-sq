package com.songqi.lottery.domain.award.service.goods.impl;

import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.award.model.req.GoodsReq;
import com.songqi.lottery.domain.award.model.res.DistributionRes;
import com.songqi.lottery.domain.award.service.goods.BaseDistribution;
import com.songqi.lottery.domain.award.service.goods.IDistributionGoods;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description:描述类商品，以文字形式展示给用户
 */
@Slf4j
@Component
public class DescGoods extends BaseDistribution implements IDistributionGoods {
    @Override
    public DistributionRes doDistribution(GoodsReq req) {

        // 模拟调用描述类
        log.info("模拟调用文字类 uId：{} awardContent：{}", req.getuId(), req.getAwardContent());

        super.updateUserAwardState(req.getuId(), req.getOrderId(), req.getAwardId(), Constants.AwardState.SUCCESS.getCode(), Constants.AwardState.SUCCESS.getInfo());

        return new DistributionRes(req.getuId(), Constants.AwardState.SUCCESS.getCode(), Constants.AwardState.SUCCESS.getInfo());
    }

    @Override
    public Integer getDistributionGoodsName() {
        return Constants.AwardType.DESC.getCode();
    }
}
