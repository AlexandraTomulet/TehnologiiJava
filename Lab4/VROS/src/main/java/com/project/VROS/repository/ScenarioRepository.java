package com.project.VROS.repository;

import com.project.VROS.entity.Scenario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScenarioRepository
        extends JpaRepository<Scenario, Long> {
}
