package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarLeidaRequestDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarTodasLeidasResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NoLeidasCountResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NotificacionResponseDTO;
import com.comunidad.gateway.service.NotificacionesService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionesController {

    private final NotificacionesService notificacionesService;

    @GetMapping
    public PagedResponseDTO<List<NotificacionResponseDTO>> obtenerNotificaciones(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        return notificacionesService.obtenerNotificaciones(authorizationHeader);
    }

    @PatchMapping("/{id}")
    public NotificacionResponseDTO marcarLeida(
            @PathVariable Long id,
            @RequestBody MarcarLeidaRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return notificacionesService.marcarLeida(id, request, authorizationHeader);
    }

    @DeleteMapping("/{id}")
    public void eliminarNotificacion(@PathVariable Long id, HttpServletRequest httpRequest) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        notificacionesService.eliminarNotificacion(id, authorizationHeader);
    }

    @GetMapping("/no-leidas-count")
    public NoLeidasCountResponseDTO obtenerNoLeidasCount(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        return notificacionesService.obtenerNoLeidasCount(authorizationHeader);
    }

    @PostMapping("/marcar-todas-leidas")
    public MarcarTodasLeidasResponseDTO marcarTodasLeidas(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        return notificacionesService.marcarTodasLeidas(authorizationHeader);
    }
}