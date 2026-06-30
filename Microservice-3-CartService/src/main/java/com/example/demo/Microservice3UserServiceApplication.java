package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.demo.service")
public class Microservice3UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Microservice3UserServiceApplication.class, args);
	}

		
}
