package com.project.VROS.scenario.internal;

import com.project.VROS.scenario.Scenario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScenarioRepository
        extends JpaRepository<Scenario, Long> {
}
