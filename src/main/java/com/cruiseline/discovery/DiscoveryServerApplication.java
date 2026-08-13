package com.cruiseline.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Eureka service registry.
 *
 * Every other microservice registers itself here on startup, and the API
 * gateway looks services up here to route requests to them. This is the first
 * app you should start.
 *
 * After it starts, open http://localhost:8761 in a browser to see the
 * dashboard of registered services.
 */
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
    }
}
