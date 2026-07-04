package com.comunidad.gateway.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient djangoWebClient(
            DjangoProperties properties,
            ExchangeFilterFunction logRequest,
            ExchangeFilterFunction logResponse
    ) {

        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                .responseTimeout(Duration.ofSeconds(10))
                .doOnConnected(conn ->
                        conn.addHandlerLast(new ReadTimeoutHandler(10, TimeUnit.SECONDS))
                                .addHandlerLast(new WriteTimeoutHandler(10, TimeUnit.SECONDS))
                );

        return WebClient.builder()
                .baseUrl(properties.url())
                .filter(forwardAuthorizationHeader())
                .filter(logRequest)
                .filter(logResponse)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }

    private ExchangeFilterFunction forwardAuthorizationHeader() {
        return (request, next) -> {

            ServletRequestAttributes attrs =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

            if (attrs == null) {
                return next.exchange(request);
            }

            HttpServletRequest servletRequest = attrs.getRequest();

            String authorization =
                    servletRequest.getHeader(HttpHeaders.AUTHORIZATION);

            if (authorization == null || authorization.trim().isBlank()) {
                return next.exchange(request);
            }

            String cleanAuthorization = authorization.trim();

            if (!cleanAuthorization.startsWith("Bearer ")) {
                return next.exchange(request);
            }

            String token = cleanAuthorization.substring("Bearer ".length()).trim();

            if (token.isBlank() || token.equalsIgnoreCase("null")) {
                return next.exchange(request);
            }

            ClientRequest newRequest = ClientRequest.from(request)
                    .headers(headers -> {
                        headers.remove(HttpHeaders.AUTHORIZATION);
                        headers.setBearerAuth(token);
                    })
                    .build();

            return next.exchange(newRequest);
        };
    }
}