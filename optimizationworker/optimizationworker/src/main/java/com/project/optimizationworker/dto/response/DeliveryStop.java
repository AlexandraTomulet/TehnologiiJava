package com.project.optimizationworker.dto.response;

public record DeliveryStop(
        Long deliveryId,
        Long customerId,
        String customerName,
        String coordinates
) {}