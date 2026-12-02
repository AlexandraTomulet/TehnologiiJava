
package com.project.VROS.scenario.api;

import com.project.VROS.scenario.Scenario;

import java.util.Optional;

public interface ScenarioApi {
    Optional<Scenario> findById(Long id);
}
