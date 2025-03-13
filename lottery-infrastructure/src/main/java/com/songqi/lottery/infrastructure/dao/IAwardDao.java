package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.infrastructure.po.Award;
import org.apache.ibatis.annotations.Mapper;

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
}
