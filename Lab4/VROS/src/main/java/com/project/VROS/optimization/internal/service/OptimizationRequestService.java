
package com.project.VROS.optimization.internal.service;

import com.project.VROS.scenario.Scenario;
import com.project.VROS.scenario.api.ScenarioApi;
import com.project.VROS.fleet.Vehicle;
import com.project.VROS.delivery.Delivery;
import com.project.VROS.optimization.internal.dto.OptimizationRequest;
import com.project.VROS.optimization.internal.dto.VehicleData;
import com.project.VROS.optimization.internal.dto.DeliveryData;
import com.project.VROS.optimization.internal.producer.OptimizationProducer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OptimizationRequestService {

    private final ScenarioApi scenarioApi;
    private final OptimizationProducer optimizationProducer;
    private final OptimizationResultStore resultStore;

    public OptimizationRequestService(
            ScenarioApi scenarioApi,
            OptimizationProducer optimizationProducer,
            OptimizationResultStore resultStore) {

        this.scenarioApi = scenarioApi;
        this.optimizationProducer = optimizationProducer;
        this.resultStore = resultStore;
    }

    public void submitOptimization(Long scenarioId) {

        Scenario scenario = scenarioApi.findById(scenarioId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Scenario not found: " + scenarioId));

        List<VehicleData> vehicles = scenario.getVehicles()
                .stream()
                .filter(vehicle ->
                        Boolean.TRUE.equals(vehicle.getAvailable()))
                .map(this::mapVehicle)
                .toList();

        List<DeliveryData> deliveries = scenario.getDeliveries()
                .stream()
                .map(this::mapDelivery)
                .toList();

        OptimizationRequest request = new OptimizationRequest(
                scenario.getId(),
                scenario.getName(),
                vehicles,
                deliveries
        );

        resultStore.markPending(scenarioId);
        optimizationProducer.sendOptimizationRequest(request);
    }

    private VehicleData mapVehicle(Vehicle vehicle) {
        return new VehicleData(
                vehicle.getId(),
                vehicle.getName(),
                vehicle.getCapacity(),
                vehicle.getDepot().getCoordinates()
        );
    }

    private DeliveryData mapDelivery(Delivery delivery) {
        return new DeliveryData(
                delivery.getId(),
                delivery.getQuantity(),
                delivery.getCustomer().getId(),
                delivery.getCustomer().getName(),
                delivery.getCustomer().getCoordinates()
        );
    }
}
