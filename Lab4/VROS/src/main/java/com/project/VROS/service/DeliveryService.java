package com.project.VROS.service;

import com.project.VROS.entity.Delivery;
import com.project.VROS.repository.DeliveryRepository;
import com.project.VROS.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {

    private final DeliveryRepository repository;
    private final CustomerRepository customerRepository;

    public DeliveryService(DeliveryRepository repository,
                           CustomerRepository customerRepository) {
        this.repository = repository;
        this.customerRepository = customerRepository;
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

    public Delivery create(Long customerId, Integer quantity,
                           String notes) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        Delivery delivery = new Delivery(
                customer, quantity, notes, LocalDateTime.now());

        return repository.save(delivery);
    }

    public Delivery update(Long id, Long customerId,
                           Integer quantity, String notes) {
        Delivery delivery = repository.findById(id)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Delivery not found: " + id));

        var customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Customer not found: " + customerId));

        delivery.setCustomer(customer);
        delivery.setQuantity(quantity);
        delivery.setNotes(notes);

        return repository.save(delivery);
    }

}
