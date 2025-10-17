package com.pharmatech.multiclientsaas.controller;

import com.pharmatech.multiclientsaas.billing.service.SubscriptionService;
import com.pharmatech.multiclientsaas.billing.Subscription;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tenants/{tenantId}/subscriptions")
public class SubscriptionController {
    private final SubscriptionService svc;
    public SubscriptionController(SubscriptionService svc) { this.svc = svc; }

    @PostMapping
    @PreAuthorize("hasRole('TENANT_ADMIN')")
    public ResponseEntity<Subscription> create(@PathVariable String tenantId, @RequestParam String planId) {
        Subscription s = svc.createSubscription(tenantId, planId, 1000L);
        return ResponseEntity.status(HttpStatus.CREATED).body(s);
    }
}
