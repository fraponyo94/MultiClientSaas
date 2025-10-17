package com.pharmatech.multiclientsaas.billing;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    private String id = UUID.randomUUID().toString();
    private String invoiceId;
    private Long amountCents;
    private String provider;
    private String providerPaymentId;
    private String status; // INIT, SUCCESS, FAILED
    private Instant createdAt = Instant.now();
}
