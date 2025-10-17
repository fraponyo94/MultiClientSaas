package com.pharmatech.multiclientsaas.billing;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "invoice")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {
    @Id
    private String id = UUID.randomUUID().toString();
    private String tenantId;
    private String subscriptionId;
    private Long amountCents;
    private String currency;
    private Long taxCents = 0L;
    private Long platformCutCents;
    private Long tenantAmountCents;
    private String status; // DRAFT, SENT, PAID, FAILED
    private String externalInvoiceId;
    private Instant issuedAt = Instant.now();
}
