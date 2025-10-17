package com.pharmatech.multiclientsaas.user.dto;

public record CreateUserRequest(
    String tenantId,
    String email,
    String firstName,
    String lastName
) {}

