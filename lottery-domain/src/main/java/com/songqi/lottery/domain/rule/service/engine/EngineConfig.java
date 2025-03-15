package com.songqi.lottery.domain.rule.service.engine;

import com.songqi.lottery.domain.rule.service.logic.ILogicFilter;
import com.songqi.lottery.domain.rule.service.logic.impl.UserAgeFilter;
import com.songqi.lottery.domain.rule.service.logic.impl.UserGenderFilter;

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
    private UserAgeFilter userAgeFilter;
    @Resource
    private UserGenderFilter userGenderFilter;

    @PostConstruct
    public void init() {
        logicFilterMap.put("userAge", userAgeFilter);
        logicFilterMap.put("userGender", userGenderFilter);
    }
}
