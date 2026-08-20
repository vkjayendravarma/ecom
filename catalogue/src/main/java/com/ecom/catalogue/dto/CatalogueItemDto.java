package com.ecom.catalogue.dto;

import lombok.Data;
import tools.jackson.databind.annotation.JsonSerialize;

import java.util.Optional;
import jakarta.validation.constraints.NotBlank;


@Data
@JsonSerialize
public class CatalogueItemDto {
    Long id;

    @NotBlank(message = "SKU cannot be empty")
    private String sku;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    @NotBlank(message = "ERP ID cannot be empty")
    private String erpId;
}
