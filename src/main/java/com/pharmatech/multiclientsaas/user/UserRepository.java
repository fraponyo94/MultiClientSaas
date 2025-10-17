package com.pharmatech.multiclientsaas.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, String> {
    Optional<AppUser> findByTenantIdAndEmail(String tenantId, String email);
}
