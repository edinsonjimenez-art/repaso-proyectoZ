package com.comunidad.gateway.service;

import com.comunidad.gateway.client.DonacionesClient;
import com.comunidad.gateway.dto.donaciones.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DonacionesService {

    private final DonacionesClient donacionesClient;

    public IniciarDonacionResponseDTO iniciarDonacion(
            IniciarDonacionRequestDTO request, String authorizationHeader
    ) {
        return donacionesClient.iniciarDonacion(request, authorizationHeader);
    }

    public ProcesarPagoSimuladoResponseDTO procesarPagoSimulado(
            ProcesarPagoSimuladoRequestDTO request, String authorizationHeader
    ) {
        return donacionesClient.procesarPagoSimulado(request, authorizationHeader);
    }

    public MisDonacionesResponseDTO obtenerMisDonaciones(String authorizationHeader, String estado) {
        return donacionesClient.obtenerMisDonaciones(authorizationHeader, estado);
    }

    public DonacionResponseDTO obtenerDonacionPorId(Long id, String authorizationHeader) {
        return donacionesClient.obtenerDonacionPorId(id, authorizationHeader);
    }

    public EstadisticasDonacionesResponseDTO obtenerEstadisticas() {
        return donacionesClient.obtenerEstadisticas();
    }

    public byte[] descargarBoletaPdf(Long id, String authorizationHeader) {
        return donacionesClient.descargarBoletaPdf(id, authorizationHeader);
    }
}