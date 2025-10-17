package com.pharmatech.multiclientsaas.billing;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "plan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plan {
    @Id
    private String id = UUID.randomUUID().toString();
    private String name;
    private Long priceCents;
    private String currency;
    private String billingPeriod; // e.g. MONTHLY, YEARLY
}
