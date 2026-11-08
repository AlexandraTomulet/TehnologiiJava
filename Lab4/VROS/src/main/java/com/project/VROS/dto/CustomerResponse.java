package com.project.VROS.dto;

public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        String coordinates
) {}

