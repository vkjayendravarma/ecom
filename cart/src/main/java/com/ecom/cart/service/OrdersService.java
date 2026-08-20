package com.ecom.cart.service;

import com.ecom.cart.config.Constants;
import com.ecom.cart.entity.CartItem;
import com.ecom.cart.mapper.CartItemMapper;
import com.ecom.common.dto.ConvertOrderMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.util.KafkaProduceMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class OrdersService {

    @Autowired
    KafkaProduceMessage kafkaProduceMessage;

    @Autowired
    Constants _const;

    @Autowired
    CartItemMapper _mapper;

    public String postCreateOrder(String cartId,List<CartItem> items){
        ConvertOrderMessage order = ConvertOrderMessage.builder().cartId(cartId).items(items.stream().map(_mapper::mapTo).toList()).build();
        kafkaProduceMessage.send(_const.getCART_TO_ORDER_KAFKA_TOPIC(), _const.getCART_TO_ORDER_NEW_ORDER_KAFKA_PARTITION(), cartId, KafkaEvent.NEW_ORDER.name(), cartId, order);
        return _const.getORDER_SERVICE_URL();
    }
}
