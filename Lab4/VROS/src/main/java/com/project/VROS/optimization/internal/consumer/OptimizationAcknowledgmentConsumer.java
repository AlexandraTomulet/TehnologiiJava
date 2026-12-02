package com.project.VROS.optimization.internal.consumer;

import com.project.VROS.optimization.internal.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OptimizationAcknowledgmentConsumer {

    @RabbitListener(queues = RabbitMQConfig.ACK_QUEUE)
    public void receiveAcknowledgment(String message) {

        System.out.println("Acknowledgment received from OptimizationWorker:");
        System.out.println(message);
    }
}