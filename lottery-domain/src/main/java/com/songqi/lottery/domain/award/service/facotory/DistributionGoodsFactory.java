package com.songqi.lottery.domain.award.service.facotory;

import com.songqi.lottery.domain.award.service.goods.IDistributionGoods;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description:
 */
@Service
public class DistributionGoodsFactory extends GoodsConfig{
    private static final Logger log = LoggerFactory.getLogger(DistributionGoodsFactory.class);

    /**
     * 根据奖品类型获得奖品发放类型对象
     * @param awardType
     * @return
     */
    public IDistributionGoods getDistributionGoodsService(Integer awardType){
        log.info("获取奖品发放服务类型：{}",awardType);
        return goodsMap.get(awardType);
    }
}
