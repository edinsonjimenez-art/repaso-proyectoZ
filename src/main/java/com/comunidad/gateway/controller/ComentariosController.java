package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.ComentarioRequestDTO;
import com.comunidad.gateway.dto.content.ComentarioResponseDTO;
import com.comunidad.gateway.service.ComentariosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
@RequiredArgsConstructor
public class ComentariosController {

    private final ComentariosService comentariosService;

    @GetMapping
    public PagedResponseDTO<List<ComentarioResponseDTO>> obtenerComentarios(
            HttpServletRequest request,
            @RequestParam(required = false) String noticia,
            @RequestParam(required = false) String evento
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        StringBuilder query = new StringBuilder();
        if (noticia != null) query.append("noticia=").append(noticia);
        if (evento != null) {
            if (query.length() > 0) query.append("&");
            query.append("evento=").append(evento);
        }
        return comentariosService.obtenerComentarios(authorizationHeader, query.toString());
    }

    @GetMapping("/noticia/{id}")
    public List<ComentarioResponseDTO> obtenerComentariosDeNoticia(@PathVariable Long id) {
        return comentariosService.obtenerComentariosDeNoticia(id);
    }

    @GetMapping("/evento/{id}")
    public List<ComentarioResponseDTO> obtenerComentariosDeEvento(@PathVariable Long id) {
        return comentariosService.obtenerComentariosDeEvento(id);
    }

    @PostMapping
    public ComentarioResponseDTO crearComentario(
            @Valid @RequestBody ComentarioRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return comentariosService.crearComentario(request, authorizationHeader);
    }

    @PutMapping("/{id}")
    public ComentarioResponseDTO editarComentario(
            @PathVariable Long id,
            @Valid @RequestBody ComentarioRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return comentariosService.editarComentario(id, request, authorizationHeader);
    }

    @DeleteMapping("/{id}")
    public void eliminarComentario(@PathVariable Long id, HttpServletRequest httpRequest) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        comentariosService.eliminarComentario(id, authorizationHeader);
    }
}