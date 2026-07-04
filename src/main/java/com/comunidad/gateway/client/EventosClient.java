package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.EventoResponseDTO;
import com.comunidad.gateway.dto.content.relacionados.EventoRelacionadoDTO;
import com.comunidad.gateway.dto.content.relacionados.RelacionadosResponseDTO;
import com.comunidad.gateway.dto.content.vistas.VistasResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EventosClient {

    private final WebClient djangoWebClient;

    public PagedResponseDTO<List<EventoResponseDTO>> obtenerEventos(String authorizationHeader) {
        return djangoWebClient
                .get()
                .uri("/api/v1/eventos/")
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<EventoResponseDTO>>>() {})
                .block();
    }

    public EventoResponseDTO obtenerEventoPorId(Long id, String authorizationHeader) {
        return djangoWebClient
                .get()
                .uri("/api/v1/eventos/{id}/", id)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(EventoResponseDTO.class)
                .block();
    }

    public VistasResponseDTO incrementarVistas(Long id) {
        return djangoWebClient
                .post()
                .uri("/api/v1/eventos/{id}/incrementar_vistas/", id)
                .retrieve()
                .bodyToMono(VistasResponseDTO.class)
                .block();
    }

    public RelacionadosResponseDTO<EventoRelacionadoDTO> obtenerRelacionados(Long id, Long categoriaId) {
        return djangoWebClient
                .get()
                .uri(uriBuilder -> {
                    var builder = uriBuilder.path("/api/v1/eventos/{id}/relacionados/");
                    if (categoriaId != null) {
                        builder = builder.queryParam("cat", categoriaId);
                    }
                    return builder.build(id);
                })
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<RelacionadosResponseDTO<EventoRelacionadoDTO>>() {})
                .block();
    }

    private void setAuth(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }
}