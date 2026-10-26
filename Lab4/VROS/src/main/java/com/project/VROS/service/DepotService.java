
package com.project.VROS.service;

import com.project.VROS.entity.Depot;
import com.project.VROS.repository.DepotRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepotService {

    private final DepotRepository repository;

    public DepotService(DepotRepository repository) {
        this.repository = repository;
    }

    public Depot save(Depot depot) {
        return repository.save(depot);
    }

    public Optional<Depot> findById(Long id) {
        return repository.findById(id);
    }

    public List<Depot> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
