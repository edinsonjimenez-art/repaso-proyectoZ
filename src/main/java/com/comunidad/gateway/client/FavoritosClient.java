package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoRequestDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FavoritosClient {

    private final WebClient djangoWebClient;

    /** GET /api/v1/favoritos/?tipo=NOTICIA — Django filtra por el usuario del token. */
    public PagedResponseDTO<List<FavoritoResponseDTO>> obtenerFavoritos(String authorizationHeader, String tipo) {
        String uri = "/api/v1/favoritos/";
        if (tipo != null && !tipo.isBlank()) {
            uri += "?tipo=" + tipo;
        }
        return djangoWebClient.get()
                .uri(uri)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<FavoritoResponseDTO>>>() {})
                .block();
    }

    public FavoritoResponseDTO agregarFavorito(FavoritoRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/favoritos/")
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(FavoritoResponseDTO.class)
                .block();
    }

    public void eliminarFavorito(Long id, String authorizationHeader) {
        djangoWebClient.delete()
                .uri("/api/v1/favoritos/{id}/", id)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    private void setAuth(HttpHeaders headers, String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }
    }
}