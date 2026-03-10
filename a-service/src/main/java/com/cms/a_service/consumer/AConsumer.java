package com.cms.a_service.consumer;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AConsumer {

    @RabbitListener(queues = "inventory.order.queue")
    public void consume(Object event){

        System.out.println("Received event: " + event);

    }
}
