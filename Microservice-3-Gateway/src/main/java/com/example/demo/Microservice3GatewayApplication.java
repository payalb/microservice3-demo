package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Microservice3GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(Microservice3GatewayApplication.class, args);
	}
	
}
