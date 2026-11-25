package com.project.optimizationworker.service;

import com.project.optimizationworker.dto.request.*;
import com.project.optimizationworker.dto.response.*;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GreedyVrpSolver {

    public OptimizationResult solve(OptimizationRequest request) {

        List<DeliveryData> remainingDeliveries =
                new ArrayList<>(request.deliveries());

        List<VehicleRoute> routes = new ArrayList<>();

        for (VehicleData vehicle : request.vehicles()) {

            double[] depot = parseCoordinates(vehicle.depotCoordinates());

            double currentLat = depot[0];
            double currentLon = depot[1];

            int currentLoad = 0;
            double totalDistance = 0;

            List<DeliveryStop> stops = new ArrayList<>();

            while (true) {

                DeliveryData nearest = null;
                double nearestDistance = Double.MAX_VALUE;

                for (DeliveryData delivery : remainingDeliveries) {

                    if (currentLoad + delivery.quantity() > vehicle.capacity()) {
                        continue;
                    }

                    double[] customer = parseCoordinates(
                            delivery.customerCoordinates());

                    double distance = haversine(
                            currentLat, currentLon,
                            customer[0], customer[1]);

                    if (distance < nearestDistance) {
                        nearestDistance = distance;
                        nearest = delivery;
                    }
                }

                if (nearest == null) {
                    break;
                }

                double[] coordinates =
                        parseCoordinates(nearest.customerCoordinates());

                totalDistance += nearestDistance;
                currentLat = coordinates[0];
                currentLon = coordinates[1];

                currentLoad += nearest.quantity();

                stops.add(new DeliveryStop(
                        nearest.id(),
                        nearest.customerId(),
                        nearest.customerName(),
                        nearest.customerCoordinates()
                ));

                remainingDeliveries.remove(nearest);
            }

            // Return to depot
            if (!stops.isEmpty()) {
                totalDistance += haversine(
                        currentLat, currentLon,
                        depot[0], depot[1]);
            }

            routes.add(new VehicleRoute(
                    vehicle.id(),
                    vehicle.name(),
                    stops,
                    currentLoad,
                    totalDistance
            ));
        }

        List<Long> unassignedIds = remainingDeliveries.stream()
                .map(DeliveryData::id)
                .toList();

        double totalDistance = routes.stream()
                .mapToDouble(VehicleRoute::distanceKm)
                .sum();

        return new OptimizationResult(
                request.scenarioId(),
                request.scenarioName(),
                routes,
                unassignedIds,
                totalDistance
        );
    }

    private double haversine(
            double lat1, double lon1,
            double lat2, double lon2) {

        final double earthRadius = 6371.0;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a));

        return earthRadius * c;
    }

    private double[] parseCoordinates(String coordinates) {

        String[] parts = coordinates.split(",");

        if (parts.length != 2) {
            throw new IllegalArgumentException(
                    "Invalid coordinates: " + coordinates);
        }

        return new double[]{
                Double.parseDouble(parts[0].trim()),
                Double.parseDouble(parts[1].trim())
        };
    }
}