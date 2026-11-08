package com.project.VROS.service;

import com.project.VROS.entity.Scenario;
import com.project.VROS.repository.ScenarioRepository;
import com.project.VROS.repository.VehicleRepository;
import com.project.VROS.repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ScenarioService {

    private final ScenarioRepository repository;
    private final VehicleRepository vehicleRepository;
    private final DeliveryRepository deliveryRepository;

    public ScenarioService(ScenarioRepository repository,
                           VehicleRepository vehicleRepository,
                           DeliveryRepository deliveryRepository) {
        this.repository = repository;
        this.vehicleRepository = vehicleRepository;
        this.deliveryRepository = deliveryRepository;
    }

    public Scenario save(Scenario scenario) {
        return repository.save(scenario);
    }

    public Optional<Scenario> findById(Long id) {
        return repository.findById(id);
    }

    public List<Scenario> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public Scenario create(String name,
                           java.util.Set<Long> vehicleIds,
                           java.util.Set<Long> deliveryIds) {

        Scenario scenario = new Scenario(name);

        var vehicles = vehicleRepository.findAllById(vehicleIds);
        var deliveries = deliveryRepository.findAllById(deliveryIds);

        if (vehicles.size() != vehicleIds.size()) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        if (deliveries.size() != deliveryIds.size()) {
            throw new IllegalArgumentException("Delivery not found");
        }

        scenario.setVehicles(new java.util.HashSet<>(vehicles));
        scenario.setDeliveries(new java.util.HashSet<>(deliveries));

        return repository.save(scenario);
    }


    public Scenario update(Long id, String name,
                           java.util.Set<Long> vehicleIds,
                           java.util.Set<Long> deliveryIds) {

        Scenario scenario = repository.findById(id)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Scenario not found: " + id));

        var vehicles = vehicleRepository.findAllById(vehicleIds);
        var deliveries = deliveryRepository.findAllById(deliveryIds);

        if (vehicles.size() != vehicleIds.size()
                || deliveries.size() != deliveryIds.size()) {
            throw new com.project.VROS.exception.ResourceNotFoundException(
                    "One or more vehicles or deliveries were not found");
        }

        scenario.setName(name);
        scenario.setVehicles(new java.util.HashSet<>(vehicles));
        scenario.setDeliveries(new java.util.HashSet<>(deliveries));

        return repository.save(scenario);
    }
}
