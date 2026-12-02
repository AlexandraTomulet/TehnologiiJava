package com.project.VROS.optimization.internal.dto;

public record VehicleData(
        Long id,
        String name,
        Integer capacity,
        String depotCoordinates
) {}