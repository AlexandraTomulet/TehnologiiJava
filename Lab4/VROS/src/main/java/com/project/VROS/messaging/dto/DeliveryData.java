package com.project.VROS.messaging.dto;

public record DeliveryData(
        Long id,
        Integer quantity,
        Long customerId,
        String customerName,
        String customerCoordinates
) {}