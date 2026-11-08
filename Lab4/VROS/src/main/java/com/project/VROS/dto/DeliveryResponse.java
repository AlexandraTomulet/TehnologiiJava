package com.project.VROS.dto;

import java.time.LocalDateTime;

public record DeliveryResponse(
        Long id,
        Long customerId,
        int quantity,
        String notes,
        LocalDateTime timestamp
) {}