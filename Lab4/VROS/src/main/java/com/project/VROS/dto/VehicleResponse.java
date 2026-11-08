package com.project.VROS.dto;

public record VehicleResponse(
        Long id,
        String name,
        int capacity,
        boolean available
) {}