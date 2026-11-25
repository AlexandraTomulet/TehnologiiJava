package com.project.VROS.controller;

import com.project.VROS.dto.ScenarioRequest;
import com.project.VROS.dto.ScenarioResponse;
import com.project.VROS.entity.Scenario;
import com.project.VROS.service.ScenarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import com.project.VROS.messaging.service.OptimizationRequestService;

import java.util.List;

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {

    private final ScenarioService service;
    private final OptimizationRequestService optimizationRequestService;

    public ScenarioController(
            ScenarioService service,
            OptimizationRequestService optimizationRequestService) {
        this.service = service;
        this.optimizationRequestService = optimizationRequestService;
    }

    private ScenarioResponse toResponse(Scenario s) {
        return new ScenarioResponse(
                s.getId(),
                s.getName(),
                s.getVehicles().stream()
                        .map(v -> v.getId())
                        .collect(java.util.stream.Collectors.toSet()),
                s.getDeliveries().stream()
                        .map(d -> d.getId())
                        .collect(java.util.stream.Collectors.toSet())
        );
    }

    @GetMapping
    public List<ScenarioResponse> getAll() {
        return service.findAll().stream()
                .map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ScenarioResponse getById(@PathVariable Long id) {
        return service.findById(id)
                .map(this::toResponse)
                .orElseThrow(() ->
                        new com.project.VROS.exception.ResourceNotFoundException(
                                "Scenario not found: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ScenarioResponse> create(
            @Valid @RequestBody ScenarioRequest request) {
        Scenario saved = service.create(
                request.name(),
                request.vehicleIds(),
                request.deliveryIds()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ScenarioResponse update(
            @PathVariable Long id,
            @Valid @RequestBody ScenarioRequest request) {
        return toResponse(service.update(
                id,
                request.name(),
                request.vehicleIds(),
                request.deliveryIds()
        ));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) {
            throw new com.project.VROS.exception.ResourceNotFoundException(
                    "Scenario not found: " + id);
        }

        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/optimize")
    public ResponseEntity<String> optimize(@PathVariable Long id) {

        optimizationRequestService.submitOptimization(id);

        return ResponseEntity.accepted()
                .body("Optimization request submitted for scenario: " + id);
    }
}
