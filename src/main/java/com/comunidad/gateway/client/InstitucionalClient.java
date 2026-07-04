package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.institucional.ConfiguracionComunidadResponseDTO;
import com.comunidad.gateway.dto.institucional.GaleriaImagenResponseDTO;
import com.comunidad.gateway.dto.institucional.PaginaLegalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InstitucionalClient {

    private final WebClient djangoWebClient;

    public ConfiguracionComunidadResponseDTO obtenerConfiguracion() {
        return djangoWebClient.get()
                .uri("/api/v1/configuracion/")
                .retrieve()
                .bodyToMono(ConfiguracionComunidadResponseDTO.class)
                .block();
    }

    public PaginaLegalResponseDTO obtenerPaginaLegal(String slug) {
        return djangoWebClient.get()
                .uri("/api/v1/paginas-legales/{slug}/", slug)
                .retrieve()
                .bodyToMono(PaginaLegalResponseDTO.class)
                .block();
    }

    public PagedResponseDTO<List<GaleriaImagenResponseDTO>> obtenerGaleria() {
        return djangoWebClient.get()
                .uri("/api/v1/galeria/")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<GaleriaImagenResponseDTO>>>() {})
                .block();
    }
}