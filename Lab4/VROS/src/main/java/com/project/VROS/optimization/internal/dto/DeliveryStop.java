package com.project.VROS.optimization.internal.dto;

public record DeliveryStop(
        Long deliveryId,
        Long customerId,
        String customerName,
        String coordinates
) {}