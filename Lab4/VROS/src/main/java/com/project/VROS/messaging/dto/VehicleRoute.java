package com.project.VROS.messaging.dto;

import java.util.List;

public record VehicleRoute(
        Long vehicleId,
        String vehicleName,
        List<DeliveryStop> stops,
        Integer totalLoad,
        double distanceKm
) {}