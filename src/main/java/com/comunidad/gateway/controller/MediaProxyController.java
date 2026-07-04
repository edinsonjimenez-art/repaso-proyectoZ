package com.comunidad.gateway.controller;

import com.comunidad.gateway.config.DjangoProperties;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class MediaProxyController {

    private final WebClient djangoWebClient;

    public MediaProxyController(WebClient djangoWebClient) {
        this.djangoWebClient = djangoWebClient;
    }

    @GetMapping("/media/**")
    public ResponseEntity<byte[]> getMedia(HttpServletRequest request) {

        String path = request.getRequestURI();

        return djangoWebClient
                .get()
                .uri(path)
                .exchangeToMono(response ->
                        response.bodyToMono(byte[].class)
                                .map(bytes -> {
                                    MediaType contentType = response.headers()
                                            .contentType()
                                            .orElse(MediaType.APPLICATION_OCTET_STREAM);

                                    return ResponseEntity
                                            .status(response.statusCode())
                                            .contentType(contentType)
                                            .header(HttpHeaders.CACHE_CONTROL, "public, max-age=86400")
                                            .body(bytes);
                                })
                )
                .block();
    }
}