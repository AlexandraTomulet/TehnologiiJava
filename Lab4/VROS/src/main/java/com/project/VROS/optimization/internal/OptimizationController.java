
package com.project.VROS.optimization.internal;

import com.project.VROS.optimization.internal.dto.OptimizationResult;
import com.project.VROS.optimization.internal.service.OptimizationResultStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/optimization")
public class OptimizationController {

    private final OptimizationResultStore resultStore;

    public OptimizationController(OptimizationResultStore resultStore) {
        this.resultStore = resultStore;
    }

    @GetMapping("/{scenarioId}/status")
    public ResponseEntity<String> getStatus(
            @PathVariable Long scenarioId) {

        String status = resultStore.getStatus(scenarioId);

        if (status == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(status);
    }

    @GetMapping("/{scenarioId}/result")
    public ResponseEntity<OptimizationResult> getResult(
            @PathVariable Long scenarioId) {

        OptimizationResult result = resultStore.get(scenarioId);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }
}
