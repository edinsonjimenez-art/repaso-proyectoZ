package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.donaciones.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class DonacionesClient {

    private final WebClient djangoWebClient;

    /** POST /api/v1/donaciones/iniciar/ — requiere usuario autenticado. */
    public IniciarDonacionResponseDTO iniciarDonacion(
            IniciarDonacionRequestDTO request, String authorizationHeader
    ) {
        return djangoWebClient.post()
                .uri("/api/v1/donaciones/iniciar/")
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(IniciarDonacionResponseDTO.class)
                .block();
    }

    /** POST /api/v1/donaciones/procesar-simulado/ — modo prueba, sin MP real. */
    public ProcesarPagoSimuladoResponseDTO procesarPagoSimulado(
            ProcesarPagoSimuladoRequestDTO request, String authorizationHeader
    ) {
        return djangoWebClient.post()
                .uri("/api/v1/donaciones/procesar-simulado/")
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ProcesarPagoSimuladoResponseDTO.class)
                .block();
    }

    /** GET /api/v1/donaciones/mis-donaciones/?estado=APROBADO */
    public MisDonacionesResponseDTO obtenerMisDonaciones(String authorizationHeader, String estado) {
        String uri = "/api/v1/donaciones/mis-donaciones/";
        if (estado != null && !estado.isBlank()) {
            uri += "?estado=" + estado;
        }
        return djangoWebClient.get()
                .uri(uri)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(MisDonacionesResponseDTO.class)
                .block();
    }

    /** GET /api/v1/donaciones/{id}/ — público, pero el shape varía si es dueño/admin. */
    public DonacionResponseDTO obtenerDonacionPorId(Long id, String authorizationHeader) {
        return djangoWebClient.get()
                .uri("/api/v1/donaciones/{id}/", id)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(DonacionResponseDTO.class)
                .block();
    }

    /** GET /api/v1/donaciones/estadisticas/ — público. */
    public EstadisticasDonacionesResponseDTO obtenerEstadisticas() {
        return djangoWebClient.get()
                .uri("/api/v1/donaciones/estadisticas/")
                .retrieve()
                .bodyToMono(EstadisticasDonacionesResponseDTO.class)
                .block();
    }

    public byte[] descargarBoletaPdf(Long id, String authorizationHeader) {
    return djangoWebClient.get()
            .uri("/api/v1/donaciones/{id}/boleta-pdf/", id)
            .headers(h -> setAuth(h, authorizationHeader))
            .retrieve()
            .bodyToMono(byte[].class)
            .block();
    }

    private void setAuth(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }
}