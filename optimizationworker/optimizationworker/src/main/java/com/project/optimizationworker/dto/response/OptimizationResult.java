package com.project.optimizationworker.dto.response;

import java.util.List;

public record OptimizationResult(
        Long scenarioId,
        String scenarioName,
        List<VehicleRoute> routes,
        List<Long> unassignedDeliveryIds,
        double totalDistanceKm
) {}