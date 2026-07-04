package com.comunidad.gateway.service;

import com.comunidad.gateway.client.InstitucionalClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.institucional.ConfiguracionComunidadResponseDTO;
import com.comunidad.gateway.dto.institucional.GaleriaImagenResponseDTO;
import com.comunidad.gateway.dto.institucional.PaginaLegalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstitucionalService {

    private final InstitucionalClient institucionalClient;

    public ConfiguracionComunidadResponseDTO obtenerConfiguracion() {
        return institucionalClient.obtenerConfiguracion();
    }

    public PaginaLegalResponseDTO obtenerPaginaLegal(String slug) {
        return institucionalClient.obtenerPaginaLegal(slug);
    }

    public PagedResponseDTO<List<GaleriaImagenResponseDTO>> obtenerGaleria() {
        return institucionalClient.obtenerGaleria();
    }
}