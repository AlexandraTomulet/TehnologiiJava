package com.project.VROS.optimization.internal.dto;

import java.util.List;

public record OptimizationRequest(
        Long scenarioId,
        String scenarioName,
        List<VehicleData> vehicles,
        List<DeliveryData> deliveries
) {}