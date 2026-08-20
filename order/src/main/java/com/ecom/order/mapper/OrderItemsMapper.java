package com.ecom.order.mapper;

import com.ecom.common.mapper.Mapper;
import com.ecom.order.dto.OrderItemDto;
import com.ecom.order.entity.OrderItems;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class OrderItemsMapper implements Mapper<OrderItems, OrderItemDto> {
    private final ModelMapper modelMapper;

    public OrderItemsMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    @Override
    public OrderItemDto mapTo(OrderItems item) {
        return modelMapper.map(item, OrderItemDto.class);
    }

    @Override
    public OrderItems mapFrom(OrderItemDto itemDto) {
        return modelMapper.map(itemDto, OrderItems.class);
    }
}
