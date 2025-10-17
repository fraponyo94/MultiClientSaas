package com.pharmatech.multiclientsaas.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pharmatech.multiclientsaas.tenant.Tenant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "mcs_app_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUser {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", insertable = false, updatable = false)
    @JsonIgnore
    private Tenant tenant;

    private String tenantId;
    private String status;
    private String email;
    private String passwordHash;
    private String firstName;
    private String lastName;
    private LocalDateTime modifiedAt;
    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
    private LocalDateTime dateDisabled;
    private LocalDateTime dateDeleted;

    @ManyToMany
    @JoinTable(
            name = "mcs_user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", insertable = false, updatable = false)
    @JsonIgnore
    private AppUser createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", insertable = false, updatable = false)
    @JsonIgnore
    private AppUser updatedBy;


    @Column(columnDefinition = "number(1) default 0")
    private Long resetPassword = 0L;
}
