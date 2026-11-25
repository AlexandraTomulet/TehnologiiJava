package com.project.VROS.messaging.dto;

public record DeliveryStop(
        Long deliveryId,
        Long customerId,
        String customerName,
        String coordinates
) {}