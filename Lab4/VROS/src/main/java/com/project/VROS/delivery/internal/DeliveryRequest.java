package com.project.VROS.delivery.internal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DeliveryRequest(
        @NotNull @Positive Long customerId,
        @Positive int quantity,
        String notes
) {}
