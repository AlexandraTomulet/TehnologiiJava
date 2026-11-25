
package com.project.VROS.messaging.service;

import com.project.VROS.entity.Scenario;
import com.project.VROS.entity.Vehicle;
import com.project.VROS.entity.Delivery;
import com.project.VROS.messaging.dto.OptimizationRequest;
import com.project.VROS.messaging.dto.VehicleData;
import com.project.VROS.messaging.dto.DeliveryData;
import com.project.VROS.messaging.producer.OptimizationProducer;
import com.project.VROS.service.ScenarioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OptimizationRequestService {

    private final ScenarioService scenarioService;
    private final OptimizationProducer optimizationProducer;
    private final OptimizationResultStore resultStore;

    public OptimizationRequestService(
            ScenarioService scenarioService,
            OptimizationProducer optimizationProducer,
            OptimizationResultStore resultStore) {

        this.scenarioService = scenarioService;
        this.optimizationProducer = optimizationProducer;
        this.resultStore = resultStore;
    }

    public void submitOptimization(Long scenarioId) {

        Scenario scenario = scenarioService.findById(scenarioId)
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
