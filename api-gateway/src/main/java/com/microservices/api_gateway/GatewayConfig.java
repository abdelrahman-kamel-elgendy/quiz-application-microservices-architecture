package com.microservices.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("quiz-service", r -> r.path("/api/quiz/**")
                        .uri("lb://quiz-service"))
                .route("question-service", r -> r.path("/api/question/**")
                        .uri("lb://question-service"))
                .build();
    }
}