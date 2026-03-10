package com.cms.a_service.controller;


import com.cms.a_service.producer.AProducer;
//import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//@RequiredArgsConstructor
public class AController {

    private  AProducer aProducer;

    public AController(AProducer aProducer) {
        this.aProducer = aProducer;
    }

    @GetMapping("/get")
    public void sendMessage(){
        aProducer.sendOrderCreatedEvent("hello");
    }
}
