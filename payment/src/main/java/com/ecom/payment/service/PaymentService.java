package com.ecom.payment.service;

import com.ecom.common.dto.PaymentRequestMessage;
import com.ecom.common.dto.PaymentResponseMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.enums.PaymentStatus;
import com.ecom.common.exceptions.httpExceptions.NotFoundException;
import com.ecom.common.util.KafkaProduceMessage;
import com.ecom.common.util.UUIDUtil;
import com.ecom.payment.config.Constants;
import com.ecom.payment.entity.Payment;
import com.ecom.payment.repository.PaymentsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class PaymentService {
    @Autowired
    KafkaProduceMessage kafkaProduceMessage;

    @Autowired
    PaymentsRepository _repo;

    @Autowired
    Constants _const;

    public void paymentRequest(PaymentRequestMessage message){
        switch (message.getEvent()){
            case PAYMENT_TO_COLLECT -> createNewPayment(message);
        }
    }

    public Payment getPayment(String paymentId){
       return  _repo.findById(UUID.fromString(paymentId)).orElseThrow(() -> new NotFoundException("Payment not found"));
    }

    public Payment paymentUpdate(String paymentId, PaymentStatus status){
        Payment payment = this.getPayment(paymentId);
        payment.setPaymentStatus(status);
        _repo.save(payment);
        this.paymentResponse(payment.getOrderId(), KafkaEvent.PAYMENT_RESPONSE, PaymentResponseMessage.builder()
                .amount(payment.getAmount())
                .orderId(payment.getOrderId())
                .currency(payment.getCurrency())
                .paymentId(payment.getId().toString())
                .userEmailId(payment.getUserEmailId())
                .userPhoneNumber(payment.getUserPhoneNumber())
                .build());
        return payment;
    }

    private void createNewPayment(PaymentRequestMessage message){
       Payment payment =  _repo.save(Payment.builder()
                       .orderId(message.getOrderId())
                       .paymentStatus(PaymentStatus.PAYMENT_INITIATED)
                       .amount(message.getAmount())
                       .currency(message.getCurrency())
                       .userEmailId(message.getUserEmailId())
                       .userPhoneNumber(message.getUserPhoneNumber())
               .build());
       paymentResponse(payment.getOrderId(), KafkaEvent.PAYMENT_RESPONSE, PaymentResponseMessage.builder()
               .amount(payment.getAmount())
               .orderId(payment.getOrderId())
               .currency(payment.getCurrency())
               .paymentId(payment.getId().toString())
               .userEmailId(message.getUserEmailId())
               .userPhoneNumber(message.getUserPhoneNumber())
               .build());
    }

    public void paymentResponse(String orderId, KafkaEvent event, PaymentResponseMessage message){
        log.info("responset to request {} {}", orderId, message.toString());
        kafkaProduceMessage.send(_const.getPAYMENT_REQUEST_KAFKA_TOPIC(), _const.getPAYMENT_RESPONSE_KAFKA_PARTITION(), UUIDUtil.generate(), event.name(), orderId, message);
    }

}
