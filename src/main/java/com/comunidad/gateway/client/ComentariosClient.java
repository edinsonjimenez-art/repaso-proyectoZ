package com.comunidad.gateway.client;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.ComentarioRequestDTO;
import com.comunidad.gateway.dto.content.ComentarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ComentariosClient {

    private final WebClient djangoWebClient;

    /** GET /api/v1/comentarios/?noticia={id} o ?evento={id} — lectura pública. */
    public PagedResponseDTO<List<ComentarioResponseDTO>> obtenerComentarios(
            String authorizationHeader, String queryString) {
        String uri = "/api/v1/comentarios/";
        if (queryString != null && !queryString.isBlank()) {
            uri = uri + "?" + queryString;
        }
        return djangoWebClient.get()
                .uri(uri)
                .headers(h -> setAuth(h, authorizationHeader))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PagedResponseDTO<List<ComentarioResponseDTO>>>() {})
                .block();
    }

    /** GET /api/v1/noticias/{id}/comentarios/ — solo comentarios PUBLICADOS de esa noticia. */
    public List<ComentarioResponseDTO> obtenerComentariosDeNoticia(Long noticiaId) {
        return djangoWebClient.get()
                .uri("/api/v1/noticias/{id}/comentarios/", noticiaId)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<ComentarioResponseDTO>>() {})
                .block();
    }

    /** GET /api/v1/eventos/{id}/comentarios/ — solo comentarios PUBLICADOS de ese evento. */
    public List<ComentarioResponseDTO> obtenerComentariosDeEvento(Long eventoId) {
        return djangoWebClient.get()
                .uri("/api/v1/eventos/{id}/comentarios/", eventoId)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<ComentarioResponseDTO>>() {})
                .block();
    }

    /** POST /api/v1/comentarios/ — el usuario crea un comentario. */
    public ComentarioResponseDTO crearComentario(ComentarioRequestDTO request, String authorizationHeader) {
        return djangoWebClient.post()
                .uri("/api/v1/comentarios/")
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ComentarioResponseDTO.class)
                .block();
    }

    /** PUT /api/v1/comentarios/{id}/ — el usuario edita SU PROPIO comentario. */
    public ComentarioResponseDTO editarComentario(
            Long comentarioId, ComentarioRequestDTO request, String authorizationHeader) {
        return djangoWebClient.put()
                .uri("/api/v1/comentarios/{id}/", comentarioId)
                .headers(h -> setAuth(h, authorizationHeader))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ComentarioResponseDTO.class)
                .block();
    }

    /** DELETE /api/v1/comentarios/{id}/ — el usuario elimina SU PROPIO comentario. */
    public void eliminarComentario(Long comentarioId, String authorizationHeader) {
        djangoWebClient.delete()
                .uri("/api/v1/comentarios/{id}/", comentarioId)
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