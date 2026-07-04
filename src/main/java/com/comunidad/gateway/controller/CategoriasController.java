package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.CategoriaResponseDTO;
import com.comunidad.gateway.service.CategoriasService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriasController {

    private final CategoriasService categoriasService;

    @GetMapping
    public PagedResponseDTO<List<CategoriaResponseDTO>> obtenerCategorias() {
        return categoriasService.obtenerCategorias();
    }
}