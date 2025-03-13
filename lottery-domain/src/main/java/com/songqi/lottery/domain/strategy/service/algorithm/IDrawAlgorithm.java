package com.songqi.lottery.domain.strategy.service.algorithm;

import com.songqi.lottery.domain.strategy.model.vo.AwardRateVO;

import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:抽奖算法接口
 */
public interface IDrawAlgorithm {
    /**
     * 初始化抽奖概率
     * @param strategyId
     * @param rateTupleList
     */
    void initRateTuple(Long strategyId, Integer strategyMode, List<AwardRateVO> rateTupleList);

    /**
     * 根据策略ID判断是否已经初始化概率
     * @param strategyId
     * @return
     */
    boolean isExistRateTuple(Long strategyId);

    /**
     * SecureRandom 生成随机数，索引到对应的奖品信息返回结果
     * @param strategyId
     * @param excludeAwardIds 排除掉已经不能作为抽奖的奖品ID，留给风控和空库存使用
     * @return
     */
    String randomDraw(Long strategyId, List<String> excludeAwardIds);
}
