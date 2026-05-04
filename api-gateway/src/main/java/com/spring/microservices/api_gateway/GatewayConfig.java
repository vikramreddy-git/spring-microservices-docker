package com.spring.microservices.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    /*@Bean
    public RouteLocator myRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("currency_conversion_route", r -> r.path("/currency-conversion/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://CURRENCY-CONVERSION"))
                .route("currency_exchange_route", r -> r.path("/currency-exchange/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://CURRENCY-EXCHANGE")) // Assuming this is your service name
                .build();
    }*/

    //Creating custom beans -> custom routes
    @Bean
    public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p -> p.path("/get")
                        .filters(f -> f
                                .addRequestHeader("MyHeader", "MyURI")
                                .addRequestHeader("Param", "MyValue"))
                        .uri("http://httpbin.org:80"))
                .route(p -> p.path("/currency-exchange/**")
                        .uri("lb://currency-exchange"))
                .route(p -> p.path("/currency-conversion/**")
                        .uri("lb://currency-conversion"))
                .route(p -> p.path("/currency-conversion-feign/**")
                        .uri("lb://currency-conversion"))
                .route(p -> p.path("/currency-conversion-new/**")
                        .filters(f -> f.rewritePath(
                                "/currency-conversion-new/(?<segment>.*)",
                                "/currency-conversion-feign/${segment}"))
                        .uri("lb://currency-conversion"))
                .build();
    }
}

/* **** The logs New routes count: 0 combined with WeightCalculatorWebFilter confirm that
 **** the Gateway infrastructure is running perfectly, but it is ignoring your properties/YAML configuration entirely.
 *
 * So we are using Java Configuration -> forcing the gateway to use these routes
 *
 * ****** Using filters -> can implement Authentication, Authorization etc...
 * */




