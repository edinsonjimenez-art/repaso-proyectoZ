package com.comunidad.gateway.service;

import com.comunidad.gateway.client.ReportesContenidoClient;
import com.comunidad.gateway.dto.reports.ReporteContenidoRequestDTO;
import com.comunidad.gateway.dto.reports.ReporteContenidoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportesContenidoService {

    private final ReportesContenidoClient reportesContenidoClient;

    public ReporteContenidoResponseDTO crearReporte(
            ReporteContenidoRequestDTO request, String authorizationHeader
    ) {
        return reportesContenidoClient.crearReporte(request, authorizationHeader);
    }
}