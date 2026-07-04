package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.ComiteComunalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ComiteComunalClient {

    private final WebClient djangoWebClient;

    public PagedResponseDTO<List<ComiteComunalResponseDTO>> obtenerComites() {
        return djangoWebClient.get()
                .uri("/api/v1/comites-comunales/")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<ComiteComunalResponseDTO>>>() {})
                .block();
    }
}