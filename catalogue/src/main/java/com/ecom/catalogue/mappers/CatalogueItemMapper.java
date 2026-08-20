package com.ecom.catalogue.mappers;

import com.ecom.catalogue.dto.CatalogueItemDto;
import com.ecom.catalogue.entity.CatalogueItem;
import com.ecom.common.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CatalogueItemMapper implements Mapper<CatalogueItem, CatalogueItemDto> {
    private final ModelMapper modelMapper;

    public CatalogueItemMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
    @Override
    public CatalogueItemDto mapTo(CatalogueItem item) {
        return modelMapper.map(item, CatalogueItemDto.class);
    }

    @Override
    public CatalogueItem mapFrom(CatalogueItemDto itemDto) {
        return modelMapper.map(itemDto, CatalogueItem.class);
    }
}
