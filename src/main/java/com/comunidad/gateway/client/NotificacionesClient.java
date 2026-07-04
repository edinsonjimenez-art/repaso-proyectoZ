package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarLeidaRequestDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarTodasLeidasResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NoLeidasCountResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NotificacionResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class NotificacionesClient {

    private final WebClient djangoWebClient;

    /** GET /api/v1/notificaciones/ — Django filtra por destinatario=usuario del token. */
    public PagedResponseDTO<List<NotificacionResponseDTO>> obtenerNotificaciones(String authorizationHeader) {
        return djangoWebClient.get()
                .uri("/api/v1/notificaciones/")
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<NotificacionResponseDTO>>>() {})
                .block();
    }

    /** PATCH /api/v1/notificaciones/{id}/ — marcar como leída (solo el dueño puede). */
    public NotificacionResponseDTO marcarLeida(Long id, MarcarLeidaRequestDTO request, String authorizationHeader) {
        return djangoWebClient.patch()
                .uri("/api/v1/notificaciones/{id}/", id)
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(NotificacionResponseDTO.class)
                .block();
    }

    /** DELETE /api/v1/notificaciones/{id}/ — eliminar una notificación propia. */
    public void eliminarNotificacion(Long id, String authorizationHeader) {
        djangoWebClient.delete()
                .uri("/api/v1/notificaciones/{id}/", id)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    /** GET /api/v1/notificaciones/no-leidas/count/ — contador rápido para el badge. */
    public NoLeidasCountResponseDTO obtenerNoLeidasCount(String authorizationHeader) {
        return djangoWebClient.get()
                .uri("/api/v1/notificaciones/no-leidas/count/")
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(NoLeidasCountResponseDTO.class)
                .block();
    }

    /** POST /api/v1/notificaciones/marcar-todas-leidas/ */
    public MarcarTodasLeidasResponseDTO marcarTodasLeidas(String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/notificaciones/marcar-todas-leidas/")
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(MarcarTodasLeidasResponseDTO.class)
                .block();
    }

    private void setAuth(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }
}