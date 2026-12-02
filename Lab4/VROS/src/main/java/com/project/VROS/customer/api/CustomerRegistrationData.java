package com.project.VROS.customer.api;

public record CustomerRegistrationData(
        String name,
        String email,
        String phone,
        String address,
        String coordinates,
        Long userId
) {
}