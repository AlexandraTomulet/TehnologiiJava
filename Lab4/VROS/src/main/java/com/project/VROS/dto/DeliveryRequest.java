package com.project.VROS.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record DeliveryRequest(
        @NotNull @Positive Long customerId,
        @Positive int quantity,
        String notes
) {}
