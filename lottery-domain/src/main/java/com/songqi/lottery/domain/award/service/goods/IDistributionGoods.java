package com.songqi.lottery.domain.award.service.goods;

import com.songqi.lottery.domain.award.model.req.GoodsReq;
import com.songqi.lottery.domain.award.model.res.DistributionRes;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description: 定义奖品配送接口
 */
public interface IDistributionGoods {
    /**
     * 奖品配送接口，奖品类型（1:文字描述、2:兑换码、3:优惠券、4:实物奖品）
     *
     * @param req   物品信息
     * @return      配送结果
     */
    DistributionRes doDistribution(GoodsReq req);

    /**
     * 获取奖品发放形式code
     * @return
     */
    Integer getDistributionGoodsName();

}
