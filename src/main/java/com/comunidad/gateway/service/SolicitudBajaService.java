package com.comunidad.gateway.service;

import com.comunidad.gateway.client.SolicitudBajaClient;
import com.comunidad.gateway.dto.content.baja.SolicitudBajaRequestDTO;
import com.comunidad.gateway.dto.content.baja.SolicitudBajaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SolicitudBajaService {

    private final SolicitudBajaClient solicitudBajaClient;

    public SolicitudBajaResponseDTO solicitarBaja(SolicitudBajaRequestDTO request, String authorizationHeader) {
        return solicitudBajaClient.solicitarBaja(request, authorizationHeader);
    }

    public void cancelarBaja(String authorizationHeader) {
        solicitudBajaClient.cancelarBaja(authorizationHeader);
    }
}