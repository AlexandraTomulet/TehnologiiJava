package com.project.VROS.optimization.internal.consumer;

import com.project.VROS.optimization.internal.config.RabbitMQConfig;
import com.project.VROS.optimization.internal.dto.OptimizationResult;
import com.project.VROS.optimization.internal.service.OptimizationResultStore;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OptimizationResultConsumer {

    private final ObjectMapper objectMapper;
    private final OptimizationResultStore resultStore;

    public OptimizationResultConsumer(
            ObjectMapper objectMapper,
            OptimizationResultStore resultStore) {
        this.objectMapper = objectMapper;
        this.resultStore = resultStore;
    }

    @RabbitListener(queues = RabbitMQConfig.RESULT_QUEUE)
    public void receiveResult(String message) {
        try {
            OptimizationResult result =
                    objectMapper.readValue(message, OptimizationResult.class);

            resultStore.save(result);

            System.out.println("Optimization result received for scenario: "
                    + result.scenarioId());
            System.out.println("Total distance: "
                    + result.totalDistanceKm() + " km");

        } catch (Exception e) {
            System.err.println("Failed to process optimization result: "
                    + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}