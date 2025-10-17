package com.pharmatech.multiclientsaas.billing.service;

import com.pharmatech.multiclientsaas.billing.Subscription;
import com.pharmatech.multiclientsaas.billing.Invoice;
import com.pharmatech.multiclientsaas.billing.repository.SubscriptionRepository;
import com.pharmatech.multiclientsaas.billing.repository.InvoiceRepository;
import com.pharmatech.multiclientsaas.tenant.Tenant;
import com.pharmatech.multiclientsaas.tenant.TenantRepository;
import com.pharmatech.multiclientsaas.tenant.TenantContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subRepo;
    private final InvoiceRepository invoiceRepo;
    private final TenantRepository tenantRepo;

    public SubscriptionService(SubscriptionRepository subRepo, InvoiceRepository invoiceRepo, TenantRepository tenantRepo) {
        this.subRepo = subRepo;
        this.invoiceRepo = invoiceRepo;
        this.tenantRepo = tenantRepo;
    }

    @Transactional
    public Subscription createSubscription(String tenantId, String planId, long planPriceCents) {
        String ctxTenant = TenantContext.getTenantId();
        if (ctxTenant == null || !ctxTenant.equals(tenantId)) throw new SecurityException("Tenant mismatch");

        Subscription s = new Subscription();
        s.setId(UUID.randomUUID().toString());
        s.setTenantId(tenantId);
        s.setPlanId(planId);
        s.setStatus("ACTIVE");
        s.setStartDate(LocalDate.now());
        s.setNextBillingDate(LocalDate.now().plusMonths(1));
        subRepo.save(s);

        Tenant tenant = tenantRepo.findById(tenantId).orElseThrow();
        long platformCut = computePlatformCut(planPriceCents, tenant.getCutPercent().doubleValue(), tenant.getCutFixedAmountCents());
        long tenantAmount = planPriceCents - platformCut;
        Invoice inv = new Invoice();
        inv.setId(UUID.randomUUID().toString());
        inv.setTenantId(tenantId);
        inv.setSubscriptionId(s.getId());
        inv.setAmountCents(planPriceCents);
        inv.setPlatformCutCents(platformCut);
        inv.setTenantAmountCents(tenantAmount);
        inv.setCurrency(tenant.getDefaultCurrency());
        inv.setStatus("DRAFT");
        invoiceRepo.save(inv);

        return s;
    }

    private long computePlatformCut(long amountCents, double cutPercent, long fixedCents) {
        long percentCut = (long) Math.floor(amountCents * (cutPercent / 100.0));
        return percentCut + fixedCents;
    }
}
