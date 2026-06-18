package com.example.mscourier.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ORDER_EXCHANGE = "order.exchange";

    public static final String ORDER_ASSIGNED_COURIER_QUEUE =
            "order.assigned.courier.queue";

    public static final String ORDER_ASSIGNED_COURIER_KEY =
            "order.assigned";

    public static final String ORDER_DELIVERED_QUEUE =
            "order.delivered.courier.queue";

    public static final String ORDER_DELIVERED_KEY =
            "order.delivered";

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public Queue orderAssignedCourierQueue() {
        return QueueBuilder
                .durable(ORDER_ASSIGNED_COURIER_QUEUE)
                .build();
    }

    @Bean
    public Queue orderDeliveredQueue() {
        return QueueBuilder
                .durable(ORDER_DELIVERED_QUEUE)
                .build();
    }

    @Bean
    public Binding orderAssignedBinding() {
        return BindingBuilder
                .bind(orderAssignedCourierQueue())
                .to(orderExchange())
                .with(ORDER_ASSIGNED_COURIER_KEY);
    }

    @Bean
    public Binding orderDeliveredBinding() {
        return BindingBuilder
                .bind(orderDeliveredQueue())
                .to(orderExchange())
                .with(ORDER_DELIVERED_KEY);
    }
}
