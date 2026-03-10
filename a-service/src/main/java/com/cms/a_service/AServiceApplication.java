//package com.cms.a_service;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.annotation.ComponentScan;
//
//@SpringBootApplication
//
//@ComponentScan({
//		"com.cms.a_service",
//		"com.cms.rabbitmq_common_service"
//})
//
//
//public class AServiceApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(AServiceApplication.class, args);
//	}
//
//}


package com.cms.a_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
		"com.cms.a_service",
		"com.cms.rabbitmq_common_service"
})

public class AServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AServiceApplication.class, args);
	}

}