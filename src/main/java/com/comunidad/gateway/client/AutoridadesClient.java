package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadAgrupadaResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadEstadisticasResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AutoridadesClient {

    private final WebClient djangoWebClient;

    public PagedResponseDTO<List<AutoridadResponseDTO>> obtenerAutoridades(String nivel) {
        String uri = "/api/v1/autoridades/";
        if (nivel != null && !nivel.isBlank()) uri += "?nivel=" + nivel;
        return djangoWebClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<AutoridadResponseDTO>>>() {})
                .block();
    }

    public AutoridadAgrupadaResponseDTO obtenerAgrupadas() {
        return djangoWebClient.get()
                .uri("/api/v1/autoridades/agrupadas/")
                .retrieve()
                .bodyToMono(AutoridadAgrupadaResponseDTO.class)
                .block();
    }

    public AutoridadEstadisticasResponseDTO obtenerEstadisticas() {
        return djangoWebClient.get()
                .uri("/api/v1/autoridades/estadisticas/")
                .retrieve()
                .bodyToMono(AutoridadEstadisticasResponseDTO.class)
                .block();
    }
}