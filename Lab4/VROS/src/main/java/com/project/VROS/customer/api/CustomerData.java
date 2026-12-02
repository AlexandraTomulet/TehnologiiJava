
package com.project.VROS.customer.api;

public record CustomerData(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        String coordinates
) {}
