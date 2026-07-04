package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.content.baja.SolicitudBajaRequestDTO;
import com.comunidad.gateway.dto.content.baja.SolicitudBajaResponseDTO;
import com.comunidad.gateway.service.SolicitudBajaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mi-cuenta")
@RequiredArgsConstructor
public class SolicitudBajaController {

    private final SolicitudBajaService solicitudBajaService;

    @PostMapping("/solicitar-baja")
    public SolicitudBajaResponseDTO solicitarBaja(
            @Valid @RequestBody SolicitudBajaRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return solicitudBajaService.solicitarBaja(request, authorizationHeader);
    }

    @PostMapping("/cancelar-baja")
    public void cancelarBaja(HttpServletRequest httpRequest) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        solicitudBajaService.cancelarBaja(authorizationHeader);
    }
}