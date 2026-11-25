
package com.project.VROS.messaging.service;

import com.project.VROS.messaging.dto.OptimizationResult;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OptimizationResultStore {

    private final Map<Long, OptimizationResult> results =
            new ConcurrentHashMap<>();

    private final Map<Long, String> statuses =
            new ConcurrentHashMap<>();

    public void markPending(Long scenarioId) {
        statuses.put(scenarioId, "PENDING");
        results.remove(scenarioId);
    }

    public void save(OptimizationResult result) {
        results.put(result.scenarioId(), result);
        statuses.put(result.scenarioId(), "COMPLETED");
    }

    public OptimizationResult get(Long scenarioId) {
        return results.get(scenarioId);
    }

    public String getStatus(Long scenarioId) {
        return statuses.get(scenarioId);
    }
}
