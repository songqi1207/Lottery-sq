package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.infrastructure.po.Award;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:奖品Dao层
 */
@Mapper
public interface IAwardDao {
    /**
     * 根据ID查询奖品信息
     * @param awardId
     * @return
     */
    Award queryAwardInfo(String awardId);
    /**
     * 插入奖品配置
     *
     * @param list 奖品配置
     */
    void insertList(List<Award> list);
}
