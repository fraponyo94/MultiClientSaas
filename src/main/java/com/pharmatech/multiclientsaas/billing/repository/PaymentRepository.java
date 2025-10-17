package com.pharmatech.multiclientsaas.billing.repository;

import com.pharmatech.multiclientsaas.billing.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, String> {
}
