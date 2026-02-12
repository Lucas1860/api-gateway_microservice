package com.cmsblog.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	@Bean
	public RouteLocator routes(RouteLocatorBuilder builder) {
    return builder.routes()
            .route("user", r -> r.path("/api/user/**").uri("http://localhost:8081"))
            .route("posts", r -> r.path("/api/posts/**").uri("http://localhost:8082"))
            .route("comments", r -> r.path("/api/comments/**").uri("http://localhost:8083"))
            .route("frontend", r -> r.path("/**").uri("http://localhost:8084"))
            .build();
	}
}
