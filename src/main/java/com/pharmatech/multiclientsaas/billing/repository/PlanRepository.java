package com.pharmatech.multiclientsaas.billing.repository;

import com.pharmatech.multiclientsaas.billing.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, String> {
}
