package com.ecom.cart.controller;


import com.ecom.common.dto.CartItemDto;
import com.ecom.cart.dto.CartModifyResponseDto;
import com.ecom.cart.mapper.CartItemMapper;
import com.ecom.cart.service.CartService;
import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.util.HttpResponseHandler;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class Cart {

    @Autowired
    CartService _service;

    @Autowired
    CartItemMapper mapper;

    @PostMapping()
    public ResponseEntity<JsonHttpResponse> addItemToCart(@RequestBody @Validated CartItemDto payload, HttpServletRequest request){
        String cartId = request.getHeader("x-cart-id");
        log.info("add to card item {}", cartId);
        return HttpResponseHandler.success(_service.addNewItemToCart(cartId, payload));
    }

    @GetMapping()
    public  ResponseEntity<JsonHttpResponse> getCart(HttpServletRequest request){
        String cartId = request.getHeader("x-cart-id");
        return HttpResponseHandler.success(_service.getCart(cartId).stream().map(mapper::mapTo).toList());
    }

    @PostMapping("/create-order")
    public ResponseEntity<JsonHttpResponse> convertOrder(HttpServletRequest request){
        String cartId = request.getHeader("x-cart-id");
        log.info("cart to convert order {}", cartId);
        CartModifyResponseDto cart = _service.convertToOrder(cartId);
        return HttpResponseHandler.success(cart);
    }
}
