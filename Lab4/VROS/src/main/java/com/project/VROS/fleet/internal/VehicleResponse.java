package com.project.VROS.fleet.internal;

public record VehicleResponse(
        Long id,
        String name,
        int capacity,
        boolean available
) {}