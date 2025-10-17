package com.pharmatech.multiclientsaas.controller;

import com.pharmatech.multiclientsaas.tenant.Tenant;
import com.pharmatech.multiclientsaas.tenant.TenantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/tenants")
public class TenantController {
    private final TenantRepository tenantRepo;
    public TenantController(TenantRepository tenantRepo) { this.tenantRepo = tenantRepo; }

    @PostMapping
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    public ResponseEntity<Tenant> create(@RequestBody Tenant t) {
        if (t.getId()==null) t.setId(UUID.randomUUID().toString());
        Tenant saved = tenantRepo.save(t);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('PLATFORM_ADMIN') or hasRole('TENANT_ADMIN')")
    public ResponseEntity<Tenant> get(@PathVariable String id) {
        return tenantRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
