package com.project.VROS.scenario.internal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record ScenarioRequest(
        @NotBlank @Size(max = 150) String name,
        @NotNull Set<@NotNull Long> vehicleIds,
        @NotNull Set<@NotNull Long> deliveryIds
) {}
