package com.ecom.order.service;

import com.ecom.common.dto.PaymentRequestMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.util.KafkaProduceMessage;
import com.ecom.common.util.UUIDUtil;
import com.ecom.order.config.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    KafkaProduceMessage kafkaProduceMessage;

    @Autowired
     Constants _const;

    public void requestPayment(String orderId, PaymentRequestMessage message){
        kafkaProduceMessage.send(_const.getPAYMENT_REQUEST_KAFKA_TOPIC(), _const.getPAYMENT_REQUEST_KAFKA_PARTITION(), UUIDUtil.generate(), KafkaEvent.PAYMENT_REQUEST.name(), orderId, message);
    }
}
