
package com.project.VROS.delivery.internal;

import com.project.VROS.delivery.Delivery;
import com.project.VROS.customer.api.CustomerApi;
import com.project.VROS.delivery.api.DeliveryApi;
import com.project.VROS.delivery.api.DeliveryCreated;
import org.springframework.stereotype.Service;

import org.springframework.context.ApplicationEventPublisher;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.Optional;

@Service
public class DeliveryService implements DeliveryApi {

    private final DeliveryRepository repository;
    private final CustomerApi customerApi;
    private final ApplicationEventPublisher eventPublisher;

    public DeliveryService(
            DeliveryRepository repository,
            CustomerApi customerApi,
            ApplicationEventPublisher eventPublisher) {

        this.repository = repository;
        this.customerApi = customerApi;
        this.eventPublisher = eventPublisher;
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

        var customer = customerApi.findCustomerById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        Delivery delivery = new Delivery(
                customer, quantity, notes, LocalDateTime.now());

        Delivery savedDelivery = repository.save(delivery);

        eventPublisher.publishEvent(
                new DeliveryCreated(
                        savedDelivery.getId(),
                        customer.getId(),
                        savedDelivery.getQuantity(),
                        LocalDateTime.now()
                )
        );

        return savedDelivery;
    }

    public Delivery update(Long id, Long customerId,
                           Integer quantity, String notes) {

        Delivery delivery = repository.findById(id)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Delivery not found: " + id));

        var customer = customerApi.findCustomerById(customerId)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Customer not found: " + customerId));

        delivery.setCustomer(customer);
        delivery.setQuantity(quantity);
        delivery.setNotes(notes);

        return repository.save(delivery);
    }

    @Override
    public List<Delivery> findDeliveriesByIds(Set<Long> ids) {
        return repository.findAllById(ids);
    }
}
