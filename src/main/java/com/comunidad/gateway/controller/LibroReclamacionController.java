package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.reports.LibroReclamacionRequestDTO;
import com.comunidad.gateway.dto.reports.LibroReclamacionResponseDTO;
import com.comunidad.gateway.service.LibroReclamacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/libro-reclamaciones")
@RequiredArgsConstructor
public class LibroReclamacionController {

    private final LibroReclamacionService libroReclamacionService;

    @PostMapping
    public LibroReclamacionResponseDTO crearReclamo(
            @Valid @RequestBody LibroReclamacionRequestDTO request
    ) {
        return libroReclamacionService.crearReclamo(request);
    }
}