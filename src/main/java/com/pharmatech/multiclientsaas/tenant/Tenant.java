package com.pharmatech.multiclientsaas.tenant;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;

@Entity
@Table(name = "tenant")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tenant {
    @Id
    private String id = UUID.randomUUID().toString();
    private String name;
    private String defaultCurrency = "USD";
    private String billingEmail;
    private BigDecimal cutPercent = BigDecimal.valueOf(10);
    private Long cutFixedAmountCents = 0L;
}
