package com.tripbuddy.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Entry point for the API Gateway.
 * This service routes all incoming traffic from the frontend to the appropriate backend microservices.
 */
@SpringBootApplication
@EnableDiscoveryClient // Enables communication with Eureka Server
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

}
