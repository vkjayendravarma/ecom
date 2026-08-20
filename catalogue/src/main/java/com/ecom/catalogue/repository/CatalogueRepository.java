package com.ecom.catalogue.repository;

import com.ecom.catalogue.entity.CatalogueItem;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface CatalogueRepository extends CrudRepository<CatalogueItem, Long>, PagingAndSortingRepository<CatalogueItem, Long> {
    List<CatalogueItem> findByNameContaining(String query);
}
