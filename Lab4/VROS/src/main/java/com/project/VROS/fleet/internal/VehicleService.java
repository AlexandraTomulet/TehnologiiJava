package com.project.VROS.fleet.internal;

import com.project.VROS.fleet.Vehicle;
import org.springframework.stereotype.Service;
import com.project.VROS.fleet.api.FleetApi;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class VehicleService implements FleetApi {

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

    @Override
    public List<Vehicle> findVehiclesByIds(Set<Long> ids) {
        return repository.findAllById(ids);
    }
}
