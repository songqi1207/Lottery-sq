package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.infrastructure.po.Activity;
import org.apache.ibatis.annotations.Mapper;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:活动基础信息表DAO
 */
@Mapper
public interface IActivityDao {
    /**
     * 插入数据
     * @param activity
     */
    void insert(Activity activity);
    /**
     * 根据活动ID查询活动信息
     * @param id
     * @return
     */
    Activity queryActivityById(Long id);
}
