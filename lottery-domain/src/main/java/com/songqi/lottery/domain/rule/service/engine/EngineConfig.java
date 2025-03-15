package com.songqi.lottery.domain.rule.service.engine;

import com.songqi.lottery.domain.rule.service.logic.ILogicFilter;
import com.songqi.lottery.domain.rule.service.logic.impl.UserAgeFilterI;
import com.songqi.lottery.domain.rule.service.logic.impl.UserGenderFilterI;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Date:2025/3/15
 * Author：songqi
 * Description: 规则配置
 */
public class EngineConfig {

    protected static Map<String, ILogicFilter> logicFilterMap = new ConcurrentHashMap<>();

    @Resource
    private UserAgeFilterI userAgeFilter;
    @Resource
    private UserGenderFilterI userGenderFilter;

    @PostConstruct
    public void init() {
        logicFilterMap.put("userAge", userAgeFilter);
        logicFilterMap.put("userGender", userGenderFilter);
    }
}
