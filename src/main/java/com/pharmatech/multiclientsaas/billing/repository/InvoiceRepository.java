package com.pharmatech.multiclientsaas.billing.repository;

import com.pharmatech.multiclientsaas.billing.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, String> {
    List<Invoice> findByTenantId(String tenantId);
}
