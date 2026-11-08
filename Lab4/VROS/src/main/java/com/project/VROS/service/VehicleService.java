package com.project.VROS.service;

import com.project.VROS.entity.Vehicle;
import com.project.VROS.repository.VehicleRepository;
import com.project.VROS.repository.DepotRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository repository;
    private final DepotRepository depotRepository;

    public VehicleService(VehicleRepository repository,
                          DepotRepository depotRepository) {
        this.repository = repository;
        this.depotRepository = depotRepository;
    }

    public Vehicle save(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public Optional<Vehicle> findById(Long id) {
        return repository.findById(id);
    }

    public List<Vehicle> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public Vehicle create(String name, Integer capacity) {
        var depot = depotRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("No depot exists"));

        Vehicle vehicle = new Vehicle(
                name, capacity, depot, true, null);

        return repository.save(vehicle);
    }
}
