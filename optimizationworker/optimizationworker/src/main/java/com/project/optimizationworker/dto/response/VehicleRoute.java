package com.project.optimizationworker.dto.response;

import java.util.List;

public record VehicleRoute(
        Long vehicleId,
        String vehicleName,
        List<DeliveryStop> stops,
        Integer totalLoad,
        double distanceKm
) {}