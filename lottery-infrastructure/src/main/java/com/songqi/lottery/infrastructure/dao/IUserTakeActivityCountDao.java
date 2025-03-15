package com.songqi.lottery.infrastructure.dao;

import cn.bugstack.middleware.db.router.annotation.DBRouter;
import com.songqi.lottery.infrastructure.po.UserTakeActivityCount;
import org.apache.ibatis.annotations.Mapper;

/**
 * Date:2025/3/14
 * Author：songqi
 * Description: 用户活动参与次数表Dao
 */
@Mapper
public interface IUserTakeActivityCountDao {
    /**
     * 查询用户领取次数信息
     * @param userTakeActivityCount 请求入参【活动号、用户ID】
     * @return 领取结果
     */
    @DBRouter
    UserTakeActivityCount queryUserTakeActivityCount(UserTakeActivityCount userTakeActivityCount);

    /**
     * 插入领取次数信息
     * @param userTakeActivityCount
     */
//    @DBRouter
    void insert(UserTakeActivityCount userTakeActivityCount);

    /**
     * 更新领取次数信息
     * @param userTakeActivityCount
     * @return
     */
//    @DBRouter(key = "uId")
    int updateLeftCount(UserTakeActivityCount userTakeActivityCount);
}
