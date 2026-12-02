package com.project.VROS.fleet.api;

public record DriverRegistrationData(
        String name,
        String email,
        String phone,
        Long userId
) {
}