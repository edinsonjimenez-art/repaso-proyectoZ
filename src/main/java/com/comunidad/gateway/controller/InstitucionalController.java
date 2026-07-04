package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.institucional.ConfiguracionComunidadResponseDTO;
import com.comunidad.gateway.dto.institucional.GaleriaImagenResponseDTO;
import com.comunidad.gateway.dto.institucional.PaginaLegalResponseDTO;
import com.comunidad.gateway.service.InstitucionalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/institucional")
@RequiredArgsConstructor
public class InstitucionalController {

    private final InstitucionalService institucionalService;

    @GetMapping("/configuracion")
    public ConfiguracionComunidadResponseDTO obtenerConfiguracion() {
        return institucionalService.obtenerConfiguracion();
    }

    @GetMapping("/paginas-legales/{slug}")
    public PaginaLegalResponseDTO obtenerPaginaLegal(@PathVariable String slug) {
        return institucionalService.obtenerPaginaLegal(slug);
    }

    @GetMapping("/galeria")
    public PagedResponseDTO<List<GaleriaImagenResponseDTO>> obtenerGaleria() {
        return institucionalService.obtenerGaleria();
    }
}