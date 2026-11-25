package com.project.VROS.messaging.dto;

import java.util.List;

public record OptimizationRequest(
        Long scenarioId,
        String scenarioName,
        List<VehicleData> vehicles,
        List<DeliveryData> deliveries
) {}