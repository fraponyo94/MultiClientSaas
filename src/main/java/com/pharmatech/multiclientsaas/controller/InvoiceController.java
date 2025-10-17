package com.pharmatech.multiclientsaas.controller;

import com.pharmatech.multiclientsaas.billing.repository.InvoiceRepository;
import com.pharmatech.multiclientsaas.billing.Invoice;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tenants/{tenantId}/invoices")
public class InvoiceController {
    private final InvoiceRepository repo;
    public InvoiceController(InvoiceRepository repo) { this.repo = repo; }

    @GetMapping
    @PreAuthorize("hasRole('TENANT_ADMIN') or hasRole('TENANT_BILLING')")
    public ResponseEntity<List<Invoice>> list(@PathVariable String tenantId) {
        List<Invoice> invoices = repo.findByTenantId(tenantId);
        return ResponseEntity.ok(invoices);
    }
}
