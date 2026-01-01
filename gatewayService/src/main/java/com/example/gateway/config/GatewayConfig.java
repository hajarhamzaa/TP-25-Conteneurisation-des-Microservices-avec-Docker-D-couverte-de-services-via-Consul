package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("service-client", r -> r.path("/api/clients/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://service-client"))
                .route("service-voiture", r -> r.path("/api/voitures/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://service-voiture"))
                .build();
    }
}
