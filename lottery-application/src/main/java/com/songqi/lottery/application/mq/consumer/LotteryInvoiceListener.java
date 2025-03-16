package com.songqi.lottery.application.mq.consumer;

import cn.hutool.core.lang.Assert;
import com.alibaba.fastjson.JSON;
import com.songqi.lottery.common.Constants;
import com.songqi.lottery.domain.activity.model.vo.InvoiceVO;
import com.songqi.lottery.domain.award.model.req.GoodsReq;
import com.songqi.lottery.domain.award.model.res.DistributionRes;
import com.songqi.lottery.domain.award.service.facotory.DistributionGoodsFactory;
import com.songqi.lottery.domain.award.service.goods.IDistributionGoods;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * Date:2025/3/16
 * Author：songqi
 * Description: 中奖发货单监听消息
 */
@Slf4j
@Component
public class LotteryInvoiceListener {

    @Resource
    private DistributionGoodsFactory distributionGoodsFactory;

    @KafkaListener(topics = "lottery_invoice", groupId = "lottery")
    public void onMessage(ConsumerRecord<?,?> record, Acknowledgment ack, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic){
        Optional<?> message = Optional.ofNullable(record.value());
        if (!message.isPresent()){
            return;
        }
        try {
            InvoiceVO invoiceVO = JSON.parseObject((String) message.get(), InvoiceVO.class);

            IDistributionGoods distributionGoodsService = distributionGoodsFactory.getDistributionGoodsService(invoiceVO.getAwardType());
            DistributionRes distributionRes = distributionGoodsService.doDistribution(new GoodsReq(invoiceVO.getuId(), invoiceVO.getOrderId(), invoiceVO.getAwardId(), invoiceVO.getAwardName(), invoiceVO.getAwardContent()));

            Assert.isTrue(Constants.AwardState.SUCCESS.getCode().equals(distributionRes.getCode()),distributionRes.getInfo());

            log.info("消费MQ消息，完成 topic：{} bizId：{} 发奖结果：{}", topic, invoiceVO.getuId(), JSON.toJSONString(distributionRes));

            ack.acknowledge();
        }catch (Exception e){
            log.error("消费MQ消息，失败 topic：{} bizId：{} 发奖结果：{}", topic, record.key(), e.getMessage());
            throw e;
        }
    }

}
