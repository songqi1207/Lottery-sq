package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.infrastructure.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:策略Dao层
 */
@Mapper
public interface IStrategyDao {
    /**
     * 根据ID查询策略信息
     * @param strategyId
     * @return
     */
    Strategy queryStrategy(Long strategyId);
    /**
     * 插入策略配置
     *
     * @param req 策略配置
     */
    void insert(Strategy req);
}
