
package com.project.VROS.optimization.internal;

import com.project.VROS.optimization.internal.service.OptimizationRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ScenarioOptimizationController {

    private final OptimizationRequestService optimizationRequestService;

    public ScenarioOptimizationController(
            OptimizationRequestService optimizationRequestService) {
        this.optimizationRequestService = optimizationRequestService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/api/scenarios/{id}/optimize")
    public ResponseEntity<String> optimize(@PathVariable Long id) {

        optimizationRequestService.submitOptimization(id);

        return ResponseEntity.accepted()
                .body("Optimization request submitted for scenario: " + id);
    }
}
