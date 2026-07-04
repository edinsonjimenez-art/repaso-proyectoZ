package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.reports.ReporteContenidoRequestDTO;
import com.comunidad.gateway.dto.reports.ReporteContenidoResponseDTO;
import com.comunidad.gateway.service.ReportesContenidoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReportesContenidoController {

    private final ReportesContenidoService reportesContenidoService;

    @PostMapping
    public ReporteContenidoResponseDTO crearReporte(
            @Valid @RequestBody ReporteContenidoRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return reportesContenidoService.crearReporte(request, authorizationHeader);
    }
}