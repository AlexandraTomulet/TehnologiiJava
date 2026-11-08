package com.project.VROS.controller;

import com.project.VROS.dto.DeliveryRequest;
import com.project.VROS.dto.DeliveryResponse;
import com.project.VROS.entity.Delivery;
import com.project.VROS.service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    private DeliveryResponse toResponse(Delivery d) {
        return new DeliveryResponse(
                d.getId(),
                d.getCustomer().getId(),
                d.getQuantity(),
                d.getNotes(),
                d.getTimestamp()
        );
    }

    @GetMapping
    public List<DeliveryResponse> getAll() {
        return service.findAll().stream()
                .map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public DeliveryResponse getById(@PathVariable Long id) {
        return service.findById(id)
                .map(this::toResponse)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Delivery not found: " + id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")
    @PostMapping
    public ResponseEntity<DeliveryResponse> create(
            @Valid @RequestBody DeliveryRequest request) {
        Delivery saved = service.create(
                request.customerId(),
                request.quantity(),
                request.notes()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public DeliveryResponse update(
            @PathVariable Long id,
            @Valid @RequestBody DeliveryRequest request) {
        return toResponse(service.update(
                id,
                request.customerId(),
                request.quantity(),
                request.notes()
        ));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) {
            throw new com.project.VROS.exception.ResourceNotFoundException(
                    "Delivery not found: " + id);
        }

        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
