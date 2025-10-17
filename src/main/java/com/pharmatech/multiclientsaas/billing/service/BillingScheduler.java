package com.pharmatech.multiclientsaas.billing.service;

import com.pharmatech.multiclientsaas.billing.Subscription;
import com.pharmatech.multiclientsaas.billing.Invoice;
import com.pharmatech.multiclientsaas.billing.repository.SubscriptionRepository;
import com.pharmatech.multiclientsaas.billing.repository.InvoiceRepository;
import com.pharmatech.multiclientsaas.tenant.Tenant;
import com.pharmatech.multiclientsaas.tenant.TenantRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Component
public class BillingScheduler {
    private final SubscriptionRepository subRepo;
    private final InvoiceRepository invoiceRepo;
    private final TenantRepository tenantRepo;

    public BillingScheduler(SubscriptionRepository subRepo, InvoiceRepository invoiceRepo, TenantRepository tenantRepo) {
        this.subRepo = subRepo;
        this.invoiceRepo = invoiceRepo;
        this.tenantRepo = tenantRepo;
    }

    @Scheduled(cron = "0 0 2 * * ?")
    public void generateInvoices() {
        List<Subscription> due = subRepo.findByNextBillingDateBefore(LocalDate.now().plusDays(1));
        for (Subscription s : due) {
            Tenant t = tenantRepo.findById(s.getTenantId()).orElseThrow();
            long amount = 1000L; // placeholder
            long platformCut = computeCut(amount, t.getCutPercent().doubleValue(), t.getCutFixedAmountCents());
            long tenantAmount = amount - platformCut;
            Invoice inv = new Invoice();
            inv.setId(UUID.randomUUID().toString());
            inv.setTenantId(t.getId());
            inv.setSubscriptionId(s.getId());
            inv.setAmountCents(amount);
            inv.setPlatformCutCents(platformCut);
            inv.setTenantAmountCents(tenantAmount);
            inv.setCurrency(t.getDefaultCurrency());
            inv.setStatus("DRAFT");
            invoiceRepo.save(inv);
        }
    }

    private long computeCut(long amountCents, double cutPercent, long fixedCents) {
        long percentCut = (long) Math.floor(amountCents * (cutPercent / 100.0));
        return percentCut + fixedCents;
    }
}
