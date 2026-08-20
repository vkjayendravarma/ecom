package com.ecom.order.service;

import com.ecom.common.dto.ErpItemRequestMessage;
import com.ecom.common.dto.ErpItemResponseMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.util.KafkaProduceMessage;
import com.ecom.common.util.UUIDUtil;
import com.ecom.order.config.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ErpService {
    @Autowired
    KafkaProduceMessage kafkaProduceMessage;

    @Autowired
    Constants _const;


    public void requestErp(String cartId, KafkaEvent event, ErpItemRequestMessage message){
        kafkaProduceMessage.send(_const.getERP_REQUEST_KAFKA_TOPIC(), _const.getERP_REQUEST_KAFKA_PARTITION(), UUIDUtil.generate(), KafkaEvent.ERP_FREEZE.name(), cartId, message);
    }

}
