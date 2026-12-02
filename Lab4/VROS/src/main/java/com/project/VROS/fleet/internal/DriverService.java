
package com.project.VROS.fleet.internal;

import com.project.VROS.fleet.api.DriverApi;
import com.project.VROS.fleet.api.DriverRegistrationData;
import com.project.VROS.fleet.Driver;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService implements DriverApi {

    private final DriverRepository repository;

    public DriverService(DriverRepository repository) {
        this.repository = repository;
    }

    public Driver save(Driver driver) {
        return repository.save(driver);
    }

    public Optional<Driver> findById(Long id) {
        return repository.findById(id);
    }

    public List<Driver> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean driverExistsByEmail(String email) {
        return repository.findByEmail(email).isPresent();
    }

    @Override
    public void registerDriver(DriverRegistrationData data) {
        Driver driver = new Driver(
                data.name(),
                data.email(),
                data.phone()
        );

        driver.setUserId(data.userId());
        repository.save(driver);
    }
}
