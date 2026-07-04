package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.reports.ReporteContenidoRequestDTO;
import com.comunidad.gateway.dto.reports.ReporteContenidoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class ReportesContenidoClient {

    private final WebClient djangoWebClient;

    /**
     * POST /api/v1/reportes/
     * Requiere usuario autenticado (IsAuthenticated en Django).
     */
    public ReporteContenidoResponseDTO crearReporte(
            ReporteContenidoRequestDTO request, String authorizationHeader
    ) {
        return djangoWebClient
                .post()
                .uri("/api/v1/reportes/")
                .headers(h -> {
                    if (authorizationHeader != null) {
                        h.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ReporteContenidoResponseDTO.class)
                .block();
    }
}