package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.content.baja.SolicitudBajaRequestDTO;
import com.comunidad.gateway.dto.content.baja.SolicitudBajaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class SolicitudBajaClient {

    private final WebClient djangoWebClient;

    /**
     * POST /api/v1/mi-cuenta/solicitar-baja/
     * El usuario pide desactivar su propia cuenta. Requiere estar logueado.
     */
    public SolicitudBajaResponseDTO solicitarBaja(SolicitudBajaRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/mi-cuenta/solicitar-baja/")
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(SolicitudBajaResponseDTO.class)
                .block();
    }

    /**
     * POST /api/v1/mi-cuenta/cancelar-baja/
     * El usuario se arrepiente y cancela su solicitud pendiente.
     */
    public void cancelarBaja(String authorizationHeader) {
        djangoWebClient.post()
                .uri("/api/v1/mi-cuenta/cancelar-baja/")
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    private void setAuth(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }
}