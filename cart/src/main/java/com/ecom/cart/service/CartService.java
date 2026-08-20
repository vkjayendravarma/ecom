package com.ecom.cart.service;

import com.ecom.cart.dto.CartModifyResponseDto;
import com.ecom.cart.entity.CartItem;
import com.ecom.cart.repository.CartItemRepository;
import com.ecom.common.dto.CartItemDto;
import com.ecom.common.exceptions.httpExceptions.BadRequestException;
import com.ecom.common.exceptions.httpExceptions.NotFoundException;
import com.ecom.common.util.UUIDUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    CartItemRepository _repo;

    @Autowired
    OrdersService ordersService;

    public CartModifyResponseDto addNewItemToCart(String cartId, CartItemDto item){
        if (cartId == null) {
            cartId = UUIDUtil.generate();
        }

        try {
            _repo.save(CartItem.builder()
                            .cartId(cartId)
                            .sku(item.getSku())
                            .quantity(item.getQuantity())
                            .productId(item.getProductId())
                    .build());
        } catch (Exception e) {
            throw new BadRequestException(e.getMessage());
        }

        return CartModifyResponseDto.builder().cartId(cartId).message("Added items to cart").build();
    }

    public List<CartItem> getCart(String cartId){
        if (cartId == null) {
            throw  new BadRequestException("No cart id");

        }
        List<CartItem> cart = _repo.findAllByCartId(cartId);
        if (cart.isEmpty()) {
            throw new NotFoundException("Not cart items found with the id");
        }

        return cart;
    }

    public CartModifyResponseDto convertToOrder(String cartId){
        List<CartItem> cartItems = this.getCart(cartId);
        String redirectUrl = ordersService.postCreateOrder(cartId, cartItems);

        return CartModifyResponseDto.builder().cartId(cartId).message(redirectUrl).build();
    }


}
