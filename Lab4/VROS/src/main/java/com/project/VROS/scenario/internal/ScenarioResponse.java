package com.project.VROS.scenario.internal;

import java.util.Set;

public record ScenarioResponse(
        Long id,
        String name,
        Set<Long> vehicleIds,
        Set<Long> deliveryIds
) {}