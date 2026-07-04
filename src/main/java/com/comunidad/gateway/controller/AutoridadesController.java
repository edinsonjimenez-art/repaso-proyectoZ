package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadAgrupadaResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadEstadisticasResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadResponseDTO;
import com.comunidad.gateway.service.AutoridadesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autoridades")
@RequiredArgsConstructor
public class AutoridadesController {

    private final AutoridadesService autoridadesService;

    @GetMapping
    public PagedResponseDTO<List<AutoridadResponseDTO>> obtenerAutoridades(
            @RequestParam(required = false) String nivel
    ) {
        return autoridadesService.obtenerAutoridades(nivel);
    }

    @GetMapping("/agrupadas")
    public AutoridadAgrupadaResponseDTO obtenerAgrupadas() {
        return autoridadesService.obtenerAgrupadas();
    }

    @GetMapping("/estadisticas")
    public AutoridadEstadisticasResponseDTO obtenerEstadisticas() {
        return autoridadesService.obtenerEstadisticas();
    }
}