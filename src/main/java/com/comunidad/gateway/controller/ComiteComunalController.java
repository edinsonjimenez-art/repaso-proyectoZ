package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.comunidad.ComiteComunalResponseDTO;
import com.comunidad.gateway.service.ComiteComunalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comites-comunales")
@RequiredArgsConstructor
public class ComiteComunalController {

    private final ComiteComunalService comiteComunalService;

    @GetMapping
    public PagedResponseDTO<List<ComiteComunalResponseDTO>> obtenerComites() {
        return comiteComunalService.obtenerComites();
    }
}