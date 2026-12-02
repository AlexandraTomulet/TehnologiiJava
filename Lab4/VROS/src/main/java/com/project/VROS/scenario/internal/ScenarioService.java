
package com.project.VROS.scenario.internal;

import com.project.VROS.scenario.Scenario;
import com.project.VROS.fleet.api.FleetApi;
import com.project.VROS.delivery.api.DeliveryApi;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.HashSet;
import com.project.VROS.scenario.api.ScenarioApi;

@Service
public class ScenarioService implements ScenarioApi {

    private final ScenarioRepository repository;
    private final FleetApi fleetApi;
    private final DeliveryApi deliveryApi;

    public ScenarioService(
            ScenarioRepository repository,
            FleetApi fleetApi,
            DeliveryApi deliveryApi) {
        this.repository = repository;
        this.fleetApi = fleetApi;
        this.deliveryApi = deliveryApi;
    }

    public Scenario save(Scenario scenario) {
        return repository.save(scenario);
    }

    @Override
    public Optional<Scenario> findById(Long id) {
        return repository.findById(id);
    }

    public List<Scenario> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public Scenario create(
            String name,
            Set<Long> vehicleIds,
            Set<Long> deliveryIds) {

        Scenario scenario = new Scenario(name);

        var vehicles = fleetApi.findVehiclesByIds(vehicleIds);
        var deliveries = deliveryApi.findDeliveriesByIds(deliveryIds);

        if (vehicles.size() != vehicleIds.size()) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        if (deliveries.size() != deliveryIds.size()) {
            throw new IllegalArgumentException("Delivery not found");
        }

        scenario.setVehicles(new HashSet<>(vehicles));
        scenario.setDeliveries(new HashSet<>(deliveries));

        return repository.save(scenario);
    }

    public Scenario update(
            Long id,
            String name,
            Set<Long> vehicleIds,
            Set<Long> deliveryIds) {

        Scenario scenario = repository.findById(id)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Scenario not found: " + id));

        var vehicles = fleetApi.findVehiclesByIds(vehicleIds);
        var deliveries = deliveryApi.findDeliveriesByIds(deliveryIds);

        if (vehicles.size() != vehicleIds.size()
                || deliveries.size() != deliveryIds.size()) {
            throw new com.project.VROS.exception.ResourceNotFoundException(
                    "One or more vehicles or deliveries were not found");
        }

        scenario.setName(name);
        scenario.setVehicles(new HashSet<>(vehicles));
        scenario.setDeliveries(new HashSet<>(deliveries));

        return repository.save(scenario);
    }
}
