package com.ecom.order.mapper;

import com.ecom.common.exceptions.httpExceptions.NotFoundException;
import com.ecom.common.mapper.Mapper;
import com.ecom.order.dto.OrderDto;
import com.ecom.order.dto.OrderItemDto;
import com.ecom.order.entity.OrderItems;
import com.ecom.order.entity.Orders;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class OrderMapper implements Mapper<Orders, OrderDto> {
    private final ModelMapper modelMapper;

    public OrderMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    @Override
    public OrderDto mapTo(Orders item) {
        return modelMapper.map(item, OrderDto.class);
    }

    @Override
    public Orders mapFrom(OrderDto itemDto) {
        return modelMapper.map(itemDto, Orders.class);
    }

}
