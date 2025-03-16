package com.songqi.lottery.infrastructure.dao;

import com.songqi.lottery.domain.activity.model.vo.AlterStateVO;
import com.songqi.lottery.infrastructure.po.Activity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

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
     * @param activityId
     * @return
     */
    Activity queryActivityById(Long activityId);
    /**
     * 变更活动状态
     *
     * @param alterStateVO  [activityId、beforeState、afterState]
     * @return 更新数量
     */
    int alterState(AlterStateVO alterStateVO);

    /**
     * 扣减活动库存
     * @param activityId 活动ID
     * @return 更新数量
     */
    int subtractionActivityStock(Long activityId);

    /**
     * 扫描待处理的活动列表，状态为：通过、活动中
     *
     * @param id ID
     * @return 待处理的活动集合
     */
    List<Activity> scanToDoActivityList(Long id);

    /**
     * 更新用户领取活动后，活动库存
     *
     * @param activity  入参
     */
    void updateActivityStock(Activity activity);
}
