package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.EventoResponseDTO;
import com.comunidad.gateway.dto.content.relacionados.EventoRelacionadoDTO;
import com.comunidad.gateway.dto.content.relacionados.RelacionadosResponseDTO;
import com.comunidad.gateway.dto.content.vistas.VistasResponseDTO;
import com.comunidad.gateway.service.EventosService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventosController {

    private final EventosService eventosService;

    @GetMapping
    public PagedResponseDTO<List<EventoResponseDTO>> obtenerEventos(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        return eventosService.obtenerEventos(authorizationHeader);
    }

    @GetMapping("/{id}")
    public EventoResponseDTO obtenerEventoPorId(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        return eventosService.obtenerEventoPorId(id, authorizationHeader);
    }

    @PostMapping("/{id}/incrementar-vistas")
    public VistasResponseDTO incrementarVistas(@PathVariable Long id) {
        return eventosService.incrementarVistas(id);
    }

    @GetMapping("/{id}/relacionados")
    public RelacionadosResponseDTO<EventoRelacionadoDTO> obtenerRelacionados(
            @PathVariable Long id,
            @RequestParam(required = false) Long cat
    ) {
        return eventosService.obtenerRelacionados(id, cat);
    }
}