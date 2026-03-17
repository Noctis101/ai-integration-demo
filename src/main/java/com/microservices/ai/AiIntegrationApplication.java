package com.microservices.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot Application for AI Integration Demo.
 * <p>
 * This microservice demonstrates two key patterns:
 * 1. Output Sanitization - Using strict schemas to prevent prompt injection
 * 2. Semantic Similarity Testing - Testing LLM outputs probabilistically
 */
@SpringBootApplication
public class AiIntegrationApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(AiIntegrationApplication.class, args);
    }
}
