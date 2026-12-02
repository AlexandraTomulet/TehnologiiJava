package com.project.VROS.optimization.internal.dto;

public record DeliveryData(
        Long id,
        Integer quantity,
        Long customerId,
        String customerName,
        String customerCoordinates
) {}