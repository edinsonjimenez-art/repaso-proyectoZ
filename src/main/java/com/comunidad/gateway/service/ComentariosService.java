package com.comunidad.gateway.service;

import com.comunidad.gateway.client.ComentariosClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.ComentarioRequestDTO;
import com.comunidad.gateway.dto.content.ComentarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComentariosService {

    private final ComentariosClient comentariosClient;

    public PagedResponseDTO<List<ComentarioResponseDTO>> obtenerComentarios(
            String authorizationHeader, String queryString) {
        return comentariosClient.obtenerComentarios(authorizationHeader, queryString);
    }

    public List<ComentarioResponseDTO> obtenerComentariosDeNoticia(Long noticiaId) {
        return comentariosClient.obtenerComentariosDeNoticia(noticiaId);
    }

    public List<ComentarioResponseDTO> obtenerComentariosDeEvento(Long eventoId) {
        return comentariosClient.obtenerComentariosDeEvento(eventoId);
    }

    public ComentarioResponseDTO crearComentario(ComentarioRequestDTO request, String authorizationHeader) {
        return comentariosClient.crearComentario(request, authorizationHeader);
    }

    public ComentarioResponseDTO editarComentario(
            Long comentarioId, ComentarioRequestDTO request, String authorizationHeader) {
        return comentariosClient.editarComentario(comentarioId, request, authorizationHeader);
    }

    public void eliminarComentario(Long comentarioId, String authorizationHeader) {
        comentariosClient.eliminarComentario(comentarioId, authorizationHeader);
    }
}