package com.project.VROS.controller;

import com.project.VROS.dto.VehicleRequest;
import com.project.VROS.dto.VehicleResponse;
import com.project.VROS.entity.Vehicle;
import com.project.VROS.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    private VehicleResponse toResponse(Vehicle v) {
        return new VehicleResponse(
                v.getId(), v.getName(), v.getCapacity(), v.getAvailable());
    }

    @GetMapping
    public List<VehicleResponse> getAll() {
        return service.findAll().stream()
                .map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public VehicleResponse getById(@PathVariable Long id) {
        return service.findById(id)
                .map(this::toResponse)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Vehicle not found: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<VehicleResponse> create(
            @Valid @RequestBody VehicleRequest request) {
        Vehicle saved = service.create(
                request.name(), request.capacity());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public VehicleResponse update(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequest request) {
        Vehicle vehicle = service.findById(id)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Vehicle not found: " + id));

        vehicle.setName(request.name());
        vehicle.setCapacity(request.capacity());

        return toResponse(service.save(vehicle));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) {
            throw new com.project.VROS.exception.ResourceNotFoundException(
                    "Vehicle not found: " + id);
        }

        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
