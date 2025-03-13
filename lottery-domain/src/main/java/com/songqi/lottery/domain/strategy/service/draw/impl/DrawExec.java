package com.songqi.lottery.domain.strategy.service.draw.impl;

import com.songqi.lottery.domain.strategy.model.aggregates.StrategyRich;
import com.songqi.lottery.domain.strategy.model.req.DrawReq;
import com.songqi.lottery.domain.strategy.model.res.DrawResult;
import com.songqi.lottery.domain.strategy.repository.IStrategyRepository;
import com.songqi.lottery.domain.strategy.service.algorithm.IDrawAlgorithm;
import com.songqi.lottery.domain.strategy.service.draw.BaseDraw;
import com.songqi.lottery.domain.strategy.service.draw.IDrawExec;
import com.songqi.lottery.infrastructure.po.Award;
import com.songqi.lottery.infrastructure.po.Strategy;
import com.songqi.lottery.infrastructure.po.StrategyDetail;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:
 */
@Slf4j
@Service("drawExec")
public class DrawExec extends BaseDraw implements IDrawExec {
    @Resource
    private IStrategyRepository strategyRepository;


    @Override
    public DrawResult doDrawExec(DrawReq req) {
        log.info("执行抽奖策略开始，strategyId：{}",req.getStrategyId());

        //1. 获取抽奖策略配置数据
        Long strategyId = req.getStrategyId();
        StrategyRich strategyRich = strategyRepository.queryStrategyRich(strategyId);
        Strategy strategy = strategyRich.getStrategy();
        List<StrategyDetail> strategyDetailList = strategyRich.getStrategyDetailList();

        //2. 校验和初始化数据
        Integer strategyMode = strategy.getStrategyMode();
        checkAndInitRateData(strategyId, strategyMode, strategyDetailList);

        //3. 根据策略方式抽奖
        IDrawAlgorithm drawAlgorithm = drawAlgorithmMap.get(strategyMode);
        String awardId = drawAlgorithm.randomDraw(strategyId, new ArrayList<>());

        //4. 获取奖品信息
        Award award = strategyRepository.queryAwardInfo(awardId);
        String uId = req.getuId();
        String awardName = award.getAwardName();
        log.info("抽奖成功，中奖用户：{} 奖品ID：{} 奖品名称：{}", uId, awardId, awardName);
        //5. 返回结果
        return new DrawResult(uId, strategyId, awardId, awardName);

    }
}
