package com.project.optimizationworker.dto.request;

public record VehicleData(
        Long id,
        String name,
        Integer capacity,
        String depotCoordinates
) {}