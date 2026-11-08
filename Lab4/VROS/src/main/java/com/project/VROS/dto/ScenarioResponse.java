package com.project.VROS.dto;

import java.util.Set;

public record ScenarioResponse(
        Long id,
        String name,
        Set<Long> vehicleIds,
        Set<Long> deliveryIds
) {}