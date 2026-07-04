package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.NoticiaResponseDTO;
import com.comunidad.gateway.dto.content.relacionados.NoticiaRelacionadaDTO;
import com.comunidad.gateway.dto.content.relacionados.RelacionadosResponseDTO;
import com.comunidad.gateway.dto.content.vistas.VistasResponseDTO;
import com.comunidad.gateway.service.NoticiasService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/noticias")
@RequiredArgsConstructor
public class NoticiasController {

    private final NoticiasService noticiasService;

    @GetMapping
    public PagedResponseDTO<List<NoticiaResponseDTO>> obtenerNoticias(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        return noticiasService.obtenerNoticias(authorizationHeader);
    }

    @GetMapping("/{id}")
    public NoticiaResponseDTO obtenerNoticiaPorId(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        return noticiasService.obtenerNoticiaPorId(id, authorizationHeader);
    }

    @PostMapping("/{id}/incrementar-vistas")
    public VistasResponseDTO incrementarVistas(@PathVariable Long id) {
        return noticiasService.incrementarVistas(id);
    }

    @GetMapping("/{id}/relacionadas")
    public RelacionadosResponseDTO<NoticiaRelacionadaDTO> obtenerRelacionadas(
            @PathVariable Long id,
            @RequestParam(required = false) Long cat
    ) {
        return noticiasService.obtenerRelacionadas(id, cat);
    }
}