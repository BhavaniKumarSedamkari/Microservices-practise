package com.example.ApiGateWay01;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder){
        return builder.routes().route("STUDENTSERVICE02", r -> r.path("/get-student")
                        .filters(f->f.circuitBreaker(config -> config
                                        .setName("StudentService02")
                                        .setFallbackUri("forward:/student-fallback")))

                .uri("lb://STUDENTSERVICE02"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> testFallback() {
        return route(GET("/student-fallback"),
                request -> ServerResponse.ok().
                        bodyValue("Student Service is taking too long or is down. Please try again later."));
    }

}
