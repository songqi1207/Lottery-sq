package com.songqi.lottery.infrastructure.reposity;

import com.songqi.lottery.domain.award.repository.IOrderRepository;
import com.songqi.lottery.infrastructure.dao.IUserStrategyExportDao;
import com.songqi.lottery.infrastructure.po.UserStrategyExport;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:奖品表仓储服务
 */
@Slf4j
@Repository
public class OrderRepository  implements IOrderRepository {

    @Resource
    private IUserStrategyExportDao userStrategyExportDao;

    @Override
    public void updateUserAwardState(String uId, Long orderId, String awardId, Integer grantState) {
        UserStrategyExport userStrategyExport = new UserStrategyExport();
        userStrategyExport.setuId(uId);
        userStrategyExport.setOrderId(orderId);
        userStrategyExport.setAwardId(awardId);
        userStrategyExport.setGrantState(grantState);
        userStrategyExportDao.updateUserAwardState(userStrategyExport);
    }
}
