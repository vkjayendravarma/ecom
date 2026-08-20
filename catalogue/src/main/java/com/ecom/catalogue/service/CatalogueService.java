package com.ecom.catalogue.service;

import com.ecom.catalogue.dto.CatalogueItemDto;
import com.ecom.catalogue.entity.CatalogueItem;
import com.ecom.catalogue.repository.CatalogueRepository;
import com.ecom.common.exceptions.httpExceptions.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogueService {

    @Autowired
    CatalogueRepository _repo;

    public CatalogueItem createNewItem(CatalogueItemDto item){
        try {
            return _repo.save(CatalogueItem.builder()
                            .sku(item.getSku())
                            .name(item.getName())
                            .description(item.getDescription())
                            .erpId(item.getErpId())
                    .build());
        } catch (Exception e) {
            if (e.getMessage().contains("ERP_ID"))
                throw new BadRequestException("item with ERP ID already exists");
            if (e.getMessage().contains("SKU"))
                throw new BadRequestException("item with SKU already exists");
            throw new BadRequestException(e.getMessage());
        }
    }

    public List<CatalogueItem> searchItem(String query){
        try {
            return _repo.findByNameContaining(query);
        } catch (Exception e) {
            if (e.getMessage().contains("ERP_ID"))
                throw new BadRequestException("item with ERP ID already exists");
            if (e.getMessage().contains("SKU"))
                throw new BadRequestException("item with SKU already exists");
            throw new BadRequestException(e.getMessage());
        }
    }
}
