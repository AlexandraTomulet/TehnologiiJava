package com.project.optimizationworker.dto.request;

import java.util.List;

public record OptimizationRequest(
        Long scenarioId,
        String scenarioName,
        List<VehicleData> vehicles,
        List<DeliveryData> deliveries
) {}