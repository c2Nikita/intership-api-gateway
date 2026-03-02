package com.innowise.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.innowise.gateway.security.JwtFilter;

@Configuration
public class GatewayConfig {

    private final JwtFilter jwtFilter;

    public GatewayConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-service", r -> r.path("/api/users/**", "/api/cards/**")
                        .filters(f -> f.filter(jwtFilter.apply(new Object())))
                        .uri("lb://user-service"))

                .route("auth-service", r -> r.path("/authenticate/**")
                        .uri("lb://authentication-service"))

                .route("order-service", r -> r.path("/api/items/**", "/api/orders/**")
                        .filters(f -> f.filter(jwtFilter.apply(new Object())))
                        .uri("lb://order-service"))
                .build();
    }
}