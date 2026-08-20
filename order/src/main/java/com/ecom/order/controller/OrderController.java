package com.ecom.order.controller;

import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.util.HttpResponseHandler;
import com.ecom.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    OrderService _service;

    @GetMapping("/{cartId}")
    public ResponseEntity<JsonHttpResponse> getOrder(@PathVariable String cartId){

//        return HttpResponseHandler.success("OK");
        return HttpResponseHandler.success(_service.getOrder(cartId));
    }

}
