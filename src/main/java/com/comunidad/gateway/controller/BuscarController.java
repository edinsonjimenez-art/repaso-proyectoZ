package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.content.busqueda.BuscarResponseDTO;
import com.comunidad.gateway.service.BuscarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/buscar")
@RequiredArgsConstructor
public class BuscarController {

    private final BuscarService buscarService;

    @GetMapping
    public BuscarResponseDTO buscarGlobal(@RequestParam String q) {
        return buscarService.buscarGlobal(q);
    }
}