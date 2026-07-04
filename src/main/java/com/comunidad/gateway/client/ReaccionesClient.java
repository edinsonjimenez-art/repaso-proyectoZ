package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.content.ReaccionRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ReaccionesClient {

    private final WebClient djangoWebClient;

    /**
     * POST /api/v1/reacciones/ — crea, actualiza (cambia LIKE<->DISLIKE) o
     * elimina (toggle-off) una reacción.
     *
     * Django puede responder:
     *   - 201/200 con el objeto Reaccion completo (creó o actualizó)
     *   - 200 con {"detail": "...", "toggled": true} (eliminó)
     *
     * Devolvemos el body crudo como String para que el Service decida
     * cómo parsearlo según el shape que traiga.
     */
    public String reaccionar(ReaccionRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/reacciones/")
                .headers(h -> {
                    if (authorizationHeader != null) {
                        h.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
                    }
                })
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}