
package com.project.optimizationworker.messaging;

import com.project.optimizationworker.config.RabbitMQConfig;
import com.project.optimizationworker.dto.request.OptimizationRequest;
import com.project.optimizationworker.dto.response.OptimizationResult;
import com.project.optimizationworker.service.GreedyVrpSolver;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OptimizationRequestConsumer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final GreedyVrpSolver solver;

    public OptimizationRequestConsumer(
            RabbitTemplate rabbitTemplate,
            ObjectMapper objectMapper,
            GreedyVrpSolver solver) {

        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
        this.solver = solver;
    }

    @RabbitListener(queues = RabbitMQConfig.REQUEST_QUEUE)
    public void receiveOptimizationRequest(String message) {

        try {
            System.out.println("Optimization request received:");
            System.out.println(message);

            OptimizationRequest request =
                    objectMapper.readValue(message, OptimizationRequest.class);

            // Send acknowledgment to VROS
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ACK_ROUTING_KEY,
                    "Optimization request received successfully"
            );

            System.out.println("Acknowledgment sent to VROS.");

            // Solve the optimization problem
            OptimizationResult result = solver.solve(request);

            String resultJson = objectMapper.writeValueAsString(result);

            // Send optimization result to VROS
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.RESULT_ROUTING_KEY,
                    resultJson
            );

            System.out.println("Optimization completed successfully.");
            System.out.println(resultJson);

        } catch (Exception e) {
            System.err.println("Optimization failed: " + e.getMessage());

            // Throw exception to activate retry and DLQ mechanism
            throw new RuntimeException("Optimization failed", e);
        }
    }
}
