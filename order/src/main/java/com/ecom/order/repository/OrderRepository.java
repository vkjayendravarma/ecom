package com.ecom.order.repository;

import com.ecom.order.entity.Orders;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends CrudRepository<Orders, UUID> {
    Optional<Orders> findByCartId(String cartId);
}
