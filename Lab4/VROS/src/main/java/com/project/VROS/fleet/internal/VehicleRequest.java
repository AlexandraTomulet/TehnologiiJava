package com.project.VROS.fleet.internal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record VehicleRequest(
        @NotBlank String name,
        @Positive int capacity
) {}
