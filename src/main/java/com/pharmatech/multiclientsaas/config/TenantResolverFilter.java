package com.pharmatech.multiclientsaas.config;

import com.pharmatech.multiclientsaas.tenant.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class TenantResolverFilter extends OncePerRequestFilter {
    private final String tenantHeader = "X-Tenant-ID";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof Jwt jwt) {
            String tenant = jwt.getClaimAsString("tenant_id");
            if (tenant != null) TenantContext.setTenantId(tenant);
        } else {
            String headerTenant = request.getHeader(tenantHeader);
            if (headerTenant != null) TenantContext.setTenantId(headerTenant);
        }
        try { filterChain.doFilter(request, response); } finally { TenantContext.clear(); }
    }
}
