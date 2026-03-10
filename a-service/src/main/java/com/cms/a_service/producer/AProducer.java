package com.cms.a_service.producer;

import com.cms.rabbitmq_common_service.constant.ExchangeNames;
import com.cms.rabbitmq_common_service.constant.RoutingKeys;
import com.cms.rabbitmq_common_service.sender.MessageSender;
//import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
//@RequiredArgsConstructor
public class AProducer {

    private  MessageSender messageSender;

    public AProducer(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void sendOrderCreatedEvent(Object event){

        messageSender.publish(
                ExchangeNames.A_EXCHANGE,
                RoutingKeys.A_KEY,
                event
        );

    }

}