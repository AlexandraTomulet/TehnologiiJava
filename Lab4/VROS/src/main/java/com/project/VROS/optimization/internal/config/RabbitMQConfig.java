
package com.project.VROS.optimization.internal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableRabbit
public class RabbitMQConfig {

    public static final String EXCHANGE = "vros.optimization.exchange";

    public static final String REQUEST_QUEUE = "optimization.requests";
    public static final String ACK_QUEUE = "optimization.acknowledgments";
    public static final String RESULT_QUEUE = "optimization.results";

    public static final String REQUEST_ROUTING_KEY = "optimization.request";
    public static final String ACK_ROUTING_KEY = "optimization.ack";
    public static final String RESULT_ROUTING_KEY = "optimization.result";
}
