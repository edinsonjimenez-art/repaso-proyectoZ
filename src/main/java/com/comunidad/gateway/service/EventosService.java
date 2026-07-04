package com.comunidad.gateway.service;

import com.comunidad.gateway.client.EventosClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.EventoResponseDTO;
import com.comunidad.gateway.dto.content.relacionados.EventoRelacionadoDTO;
import com.comunidad.gateway.dto.content.relacionados.RelacionadosResponseDTO;
import com.comunidad.gateway.dto.content.vistas.VistasResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventosService {

    private final EventosClient eventosClient;

    public PagedResponseDTO<List<EventoResponseDTO>> obtenerEventos(String authorizationHeader) {
        return eventosClient.obtenerEventos(authorizationHeader);
    }

    public EventoResponseDTO obtenerEventoPorId(Long id, String authorizationHeader) {
        return eventosClient.obtenerEventoPorId(id, authorizationHeader);
    }

    public VistasResponseDTO incrementarVistas(Long id) {
        return eventosClient.incrementarVistas(id);
    }

    public RelacionadosResponseDTO<EventoRelacionadoDTO> obtenerRelacionados(Long id, Long categoriaId) {
        return eventosClient.obtenerRelacionados(id, categoriaId);
    }
}