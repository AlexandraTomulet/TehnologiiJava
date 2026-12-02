package com.project.VROS.delivery.internal;

import java.time.LocalDateTime;

public record DeliveryResponse(
        Long id,
        Long customerId,
        int quantity,
        String notes,
        LocalDateTime timestamp
) {}