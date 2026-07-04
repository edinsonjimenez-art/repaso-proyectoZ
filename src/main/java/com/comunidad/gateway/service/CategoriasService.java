package com.comunidad.gateway.service;

import com.comunidad.gateway.client.CategoriasClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.CategoriaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriasService {

    private final CategoriasClient categoriasClient;

    public PagedResponseDTO<List<CategoriaResponseDTO>> obtenerCategorias() {
        return categoriasClient.obtenerCategorias();
    }
}