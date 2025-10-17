package com.pharmatech.multiclientsaas.billing.repository;

import com.pharmatech.multiclientsaas.billing.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    List<Subscription> findByNextBillingDateBefore(LocalDate date);
}
