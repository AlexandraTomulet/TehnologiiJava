package com.project.VROS.service;

import com.project.VROS.entity.Delivery;
import com.project.VROS.repository.DeliveryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {

    private final DeliveryRepository repository;

    public DeliveryService(DeliveryRepository repository) {
        this.repository = repository;
    }

    public Delivery save(Delivery delivery) {
        return repository.save(delivery);
    }

    public Optional<Delivery> findById(Long id) {
        return repository.findById(id);
    }

    public List<Delivery> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
