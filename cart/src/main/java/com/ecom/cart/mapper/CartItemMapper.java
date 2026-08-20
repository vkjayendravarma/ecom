package com.ecom.cart.mapper;


import com.ecom.cart.entity.CartItem;
import com.ecom.common.dto.CartItemDto;
import com.ecom.common.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CartItemMapper implements Mapper<CartItem, CartItemDto> {
    private final ModelMapper modelMapper;

    public CartItemMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    @Override
    public CartItemDto mapTo(CartItem item) {
        return modelMapper.map(item, CartItemDto.class);
    }

    @Override
    public CartItem mapFrom(CartItemDto itemDto) {
        return modelMapper.map(itemDto, CartItem.class);
    }
}
