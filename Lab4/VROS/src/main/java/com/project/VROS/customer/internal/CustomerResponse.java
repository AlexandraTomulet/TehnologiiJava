package com.project.VROS.customer.internal;

public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        String coordinates
) {}

