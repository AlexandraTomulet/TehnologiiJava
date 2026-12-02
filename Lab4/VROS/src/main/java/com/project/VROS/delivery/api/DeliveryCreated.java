
package com.project.VROS.delivery.api;

import java.time.LocalDateTime;

public record DeliveryCreated(
        Long deliveryId,
        Long customerId,
        Integer quantity,
        LocalDateTime occurredAt
) {}
