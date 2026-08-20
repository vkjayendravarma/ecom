package com.ecom.catalogue.controller;

import com.ecom.catalogue.dto.CatalogueItemDto;
import com.ecom.catalogue.entity.CatalogueItem;
import com.ecom.catalogue.mappers.CatalogueItemMapper;
import com.ecom.catalogue.service.CatalogueService;
import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.util.HttpResponseHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogue")
public class Catalogue {

    @Autowired
    CatalogueService _service;

    @Autowired
    CatalogueItemMapper mapper;

    @PostMapping()
    public ResponseEntity<JsonHttpResponse> createNewItem( @RequestBody @Validated CatalogueItemDto payload){
        return HttpResponseHandler.success(mapper.mapTo(_service.createNewItem(payload)));
    }

    @GetMapping()
    public ResponseEntity<JsonHttpResponse> search(@RequestParam String query){
        return HttpResponseHandler.success(_service.searchItem(query).stream().map(mapper::mapTo).toList());
    }
}
