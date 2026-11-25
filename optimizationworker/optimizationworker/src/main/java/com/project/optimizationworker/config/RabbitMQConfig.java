
package com.project.optimizationworker.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.ApplicationRunner;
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

    public static final String DLX_EXCHANGE = "vros.optimization.dlx";
    public static final String DLQ_QUEUE = "optimization.requests.dlq";
    public static final String DLQ_ROUTING_KEY = "optimization.request.dlq";

    @Bean
    public DirectExchange optimizationExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX_EXCHANGE);
    }

    @Bean
    public Queue optimizationRequestQueue() {
        return QueueBuilder.durable(REQUEST_QUEUE)
                .deadLetterExchange(DLX_EXCHANGE)
                .deadLetterRoutingKey(DLQ_ROUTING_KEY)
                .build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(DLQ_QUEUE).build();
    }

    @Bean
    public Queue optimizationAcknowledgmentQueue() {
        return QueueBuilder.durable(ACK_QUEUE).build();
    }

    @Bean
    public Queue optimizationResultQueue() {
        return QueueBuilder.durable(RESULT_QUEUE).build();
    }

    @Bean
    public Binding requestBinding() {
        return BindingBuilder.bind(optimizationRequestQueue())
                .to(optimizationExchange())
                .with(REQUEST_ROUTING_KEY);
    }

    @Bean
    public Binding deadLetterBinding() {
        return BindingBuilder.bind(deadLetterQueue())
                .to(deadLetterExchange())
                .with(DLQ_ROUTING_KEY);
    }

    @Bean
    public Binding acknowledgmentBinding() {
        return BindingBuilder.bind(optimizationAcknowledgmentQueue())
                .to(optimizationExchange())
                .with(ACK_ROUTING_KEY);
    }

    @Bean
    public Binding resultBinding() {
        return BindingBuilder.bind(optimizationResultQueue())
                .to(optimizationExchange())
                .with(RESULT_ROUTING_KEY);
    }

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }

    @Bean
    public ApplicationRunner initializeRabbitMQ(RabbitAdmin rabbitAdmin) {
        return args -> {
            rabbitAdmin.initialize();
            System.out.println("RabbitMQ topology initialized successfully!");
        };
    }
}
