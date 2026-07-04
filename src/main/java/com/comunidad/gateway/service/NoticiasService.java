package com.comunidad.gateway.service;

import com.comunidad.gateway.client.NoticiasClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.NoticiaResponseDTO;
import com.comunidad.gateway.dto.content.relacionados.NoticiaRelacionadaDTO;
import com.comunidad.gateway.dto.content.relacionados.RelacionadosResponseDTO;
import com.comunidad.gateway.dto.content.vistas.VistasResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoticiasService {

    private final NoticiasClient noticiasClient;

    public PagedResponseDTO<List<NoticiaResponseDTO>> obtenerNoticias(String authorizationHeader) {
        return noticiasClient.obtenerNoticias(authorizationHeader);
    }

    public NoticiaResponseDTO obtenerNoticiaPorId(Long id, String authorizationHeader) {
        return noticiasClient.obtenerNoticiaPorId(id, authorizationHeader);
    }

    public VistasResponseDTO incrementarVistas(Long id) {
        return noticiasClient.incrementarVistas(id);
    }

    public RelacionadosResponseDTO<NoticiaRelacionadaDTO> obtenerRelacionadas(Long id, Long categoriaId) {
        return noticiasClient.obtenerRelacionadas(id, categoriaId);
    }
}