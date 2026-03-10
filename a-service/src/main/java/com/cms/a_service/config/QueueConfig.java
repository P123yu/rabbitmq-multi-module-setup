package com.cms.a_service.config;

import com.cms.rabbitmq_common_service.constant.ExchangeNames;
import com.cms.rabbitmq_common_service.constant.RoutingKeys;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QueueConfig {

    @Bean
    public Queue orderQueue(){
        return new Queue("inventory.order.queue");
    }

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(ExchangeNames.A_EXCHANGE);
    }

    @Bean
    public Binding binding(Queue orderQueue, TopicExchange exchange){
        return BindingBuilder
                .bind(orderQueue)
                .to(exchange)
                .with(RoutingKeys.A_KEY);
    }

}