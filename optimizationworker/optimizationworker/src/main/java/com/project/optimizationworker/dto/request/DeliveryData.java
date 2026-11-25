package com.project.optimizationworker.dto.request;

public record DeliveryData(
        Long id,
        Integer quantity,
        Long customerId,
        String customerName,
        String customerCoordinates
) {}