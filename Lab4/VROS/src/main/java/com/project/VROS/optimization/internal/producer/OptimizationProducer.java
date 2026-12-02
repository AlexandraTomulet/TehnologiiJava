package com.project.VROS.optimization.internal.producer;

import com.project.VROS.optimization.internal.config.RabbitMQConfig;
import com.project.VROS.optimization.internal.dto.OptimizationRequest;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OptimizationProducer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public OptimizationProducer(
            RabbitTemplate rabbitTemplate,
            ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendOptimizationRequest(OptimizationRequest request) {
        try {
            String message = objectMapper.writeValueAsString(request);

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.REQUEST_ROUTING_KEY,
                    message
            );

            System.out.println("Optimization request sent for scenario: "
                    + request.scenarioId());

        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not send optimization request", e);
        }
    }
}