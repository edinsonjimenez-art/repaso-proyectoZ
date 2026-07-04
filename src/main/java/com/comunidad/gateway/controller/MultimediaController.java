package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.MultimediaResponseDTO;
import com.comunidad.gateway.service.MultimediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/multimedia")
@RequiredArgsConstructor
public class MultimediaController {

    private final MultimediaService multimediaService;

    @GetMapping
    public PagedResponseDTO<List<MultimediaResponseDTO>> obtenerMultimedia() {
        return multimediaService.obtenerMultimedia();
    }
}