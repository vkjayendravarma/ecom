package com.ecom.payment.mapper;

import com.ecom.common.mapper.Mapper;
import com.ecom.payment.dto.PaymentDto;
import com.ecom.payment.entity.Payment;
import org.modelmapper.ModelMapper;

public class PaymentMapper implements Mapper<Payment, PaymentDto> {
    private final ModelMapper modelMapper;

    public PaymentMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    @Override
    public PaymentDto mapTo(Payment item) {
        return modelMapper.map(item, PaymentDto.class);
    }

    @Override
    public Payment mapFrom(PaymentDto itemDto) {
        return modelMapper.map(itemDto, Payment.class);
    }
}
