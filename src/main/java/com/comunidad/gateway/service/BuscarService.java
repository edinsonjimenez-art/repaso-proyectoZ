package com.comunidad.gateway.service;

import com.comunidad.gateway.client.BuscarClient;
import com.comunidad.gateway.dto.content.busqueda.BuscarResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarService {

    private final BuscarClient buscarClient;

    public BuscarResponseDTO buscarGlobal(String query) {
        return buscarClient.buscarGlobal(query);
    }
}