package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.content.busqueda.BuscarResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class BuscarClient {

    private final WebClient djangoWebClient;

    /** GET /api/v1/buscar/?q=texto — público, busca en noticias, eventos y autoridades. */
    public BuscarResponseDTO buscarGlobal(String query) {
        return djangoWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/buscar/")
                        .queryParam("q", query)
                        .build())
                .retrieve()
                .bodyToMono(BuscarResponseDTO.class)
                .block();
    }
}