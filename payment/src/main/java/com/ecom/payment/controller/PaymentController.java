package com.ecom.payment.controller;


import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.util.HttpResponseHandler;
import com.ecom.payment.dto.PaymentDto;
import com.ecom.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    PaymentService _service;

    @PatchMapping("/status")
    public ResponseEntity<JsonHttpResponse> updatePaymentStatus(@RequestBody PaymentDto payload){
        return HttpResponseHandler.success(_service.paymentUpdate(payload.getPaymentId(), payload.getPaymentStatus()));
    }
}
