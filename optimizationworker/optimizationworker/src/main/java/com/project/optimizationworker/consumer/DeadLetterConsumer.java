
package com.project.optimizationworker.consumer;

import com.project.optimizationworker.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeadLetterConsumer {

    @RabbitListener(queues = RabbitMQConfig.DLQ_QUEUE)
    public void receiveFailedMessage(String message) {

        System.err.println("Message moved to Dead-Letter Queue!");
        System.err.println("Failed message: " + message);
    }
}
