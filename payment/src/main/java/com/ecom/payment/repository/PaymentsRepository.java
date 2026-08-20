package com.ecom.payment.repository;

import com.ecom.payment.entity.Payment;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface PaymentsRepository extends CrudRepository<Payment, UUID> {
}
