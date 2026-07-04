package com.comunidad.gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import reactor.core.publisher.Mono;

/**
 * Configuración de logging para el WebClient que se comunica con Django.
 * Registra método y URL de cada request/response sin exponer tokens ni datos sensibles.
 */
@Configuration
@Slf4j
public class WebClientLoggingConfig {

    @Bean
    public ExchangeFilterFunction logRequest() {
        return ExchangeFilterFunction.ofRequestProcessor(request -> {
            log.info("GATEWAY → DJANGO  {} {}", request.method(), request.url());
            return Mono.just(request);
        });
    }

    @Bean
    public ExchangeFilterFunction logResponse() {
        return ExchangeFilterFunction.ofResponseProcessor(response -> {
            log.info("DJANGO → GATEWAY  STATUS {}", response.statusCode());
            return Mono.just(response);
        });
    }
}
