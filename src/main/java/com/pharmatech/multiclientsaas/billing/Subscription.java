package com.pharmatech.multiclientsaas.billing;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "subscription")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {
    @Id
    private String id = UUID.randomUUID().toString();
    private String tenantId;
    private String planId;
    private String status; // ACTIVE, PAST_DUE, CANCELLED, TRIAL
    private LocalDate startDate;
    private LocalDate currentPeriodEnd;
    private LocalDate nextBillingDate;
    private String externalSubscriptionId;
}
