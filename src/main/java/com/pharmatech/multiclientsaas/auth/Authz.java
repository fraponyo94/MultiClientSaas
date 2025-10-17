package com.pharmatech.multiclientsaas.auth;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("authz")
public class Authz {
    public boolean isTenant(Authentication authentication, String tenantId) {
        if (authentication == null) return false;
        Object principal = authentication.getPrincipal();
        if (principal instanceof org.springframework.security.oauth2.jwt.Jwt jwt) {
            String t = jwt.getClaimAsString("tenant_id");
            return tenantId.equals(t);
        }
        return false;
    }
}
