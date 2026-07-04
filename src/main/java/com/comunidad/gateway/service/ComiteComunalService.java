package com.comunidad.gateway.service;

import com.comunidad.gateway.client.ComiteComunalClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.ComiteComunalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComiteComunalService {

    private final ComiteComunalClient comiteComunalClient;

    public PagedResponseDTO<List<ComiteComunalResponseDTO>> obtenerComites() {
        return comiteComunalClient.obtenerComites();
    }
}