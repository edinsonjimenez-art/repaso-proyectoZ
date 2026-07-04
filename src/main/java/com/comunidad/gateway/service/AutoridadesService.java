package com.comunidad.gateway.service;

import com.comunidad.gateway.client.AutoridadesClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadAgrupadaResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadEstadisticasResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutoridadesService {

    private final AutoridadesClient autoridadesClient;

    public PagedResponseDTO<List<AutoridadResponseDTO>> obtenerAutoridades(String nivel) {
        return autoridadesClient.obtenerAutoridades(nivel);
    }

    public AutoridadAgrupadaResponseDTO obtenerAgrupadas() {
        return autoridadesClient.obtenerAgrupadas();
    }

    public AutoridadEstadisticasResponseDTO obtenerEstadisticas() {
        return autoridadesClient.obtenerEstadisticas();
    }
}