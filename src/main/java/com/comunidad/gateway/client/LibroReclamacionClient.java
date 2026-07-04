package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.reports.LibroReclamacionRequestDTO;
import com.comunidad.gateway.dto.reports.LibroReclamacionResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class LibroReclamacionClient {

    private final WebClient djangoWebClient;

    /**
     * POST /api/v1/libro-reclamaciones/
     * Público (AllowAny en Django). Cualquier visitante puede crear un reclamo.
     */
    public LibroReclamacionResponseDTO crearReclamo(LibroReclamacionRequestDTO request) {
        return djangoWebClient
                .post()
                .uri("/api/v1/libro-reclamaciones/")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LibroReclamacionResponseDTO.class)
                .block();
    }
}