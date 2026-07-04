package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.CategoriaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoriasClient {

    private final WebClient djangoWebClient;

    public PagedResponseDTO<List<CategoriaResponseDTO>> obtenerCategorias() {
        return djangoWebClient
                .get()
                .uri("/api/v1/categorias/")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<CategoriaResponseDTO>>>() {})
                .block();
    }
}