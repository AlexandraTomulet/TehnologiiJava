package com.project.VROS.messaging.dto;

public record VehicleData(
        Long id,
        String name,
        Integer capacity,
        String depotCoordinates
) {}