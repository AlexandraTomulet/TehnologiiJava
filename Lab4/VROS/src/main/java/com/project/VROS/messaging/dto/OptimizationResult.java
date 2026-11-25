package com.project.VROS.messaging.dto;

import java.util.List;

public record OptimizationResult(
        Long scenarioId,
        String scenarioName,
        List<VehicleRoute> routes,
        List<Long> unassignedDeliveryIds,
        double totalDistanceKm
) {}