package com.comunidad.gateway.service;

import com.comunidad.gateway.client.NotificacionesClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarLeidaRequestDTO;
import com.comunidad.gateway.dto.notificaciones.MarcarTodasLeidasResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NoLeidasCountResponseDTO;
import com.comunidad.gateway.dto.notificaciones.NotificacionResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificacionesService {

    private final NotificacionesClient notificacionesClient;

    public PagedResponseDTO<List<NotificacionResponseDTO>> obtenerNotificaciones(String authorizationHeader) {
        return notificacionesClient.obtenerNotificaciones(authorizationHeader);
    }

    public NotificacionResponseDTO marcarLeida(Long id, MarcarLeidaRequestDTO request, String authorizationHeader) {
        return notificacionesClient.marcarLeida(id, request, authorizationHeader);
    }

    public void eliminarNotificacion(Long id, String authorizationHeader) {
        notificacionesClient.eliminarNotificacion(id, authorizationHeader);
    }

    public NoLeidasCountResponseDTO obtenerNoLeidasCount(String authorizationHeader) {
        return notificacionesClient.obtenerNoLeidasCount(authorizationHeader);
    }

    public MarcarTodasLeidasResponseDTO marcarTodasLeidas(String authorizationHeader) {
        return notificacionesClient.marcarTodasLeidas(authorizationHeader);
    }
}