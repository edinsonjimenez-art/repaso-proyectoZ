package com.comunidad.gateway.controller;

import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoRequestDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoResponseDTO;
import com.comunidad.gateway.service.FavoritosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
@RequiredArgsConstructor
public class FavoritosController {

    private final FavoritosService favoritosService;

    @GetMapping
    public PagedResponseDTO<List<FavoritoResponseDTO>> obtenerFavoritos(
            HttpServletRequest request,
            @RequestParam(required = false) String tipo
    ) {
        String authorizationHeader = request.getHeader("Authorization");
        return favoritosService.obtenerFavoritos(authorizationHeader, tipo);
    }

    @PostMapping
    public FavoritoResponseDTO agregarFavorito(
            @Valid @RequestBody FavoritoRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        return favoritosService.agregarFavorito(request, authorizationHeader);
    }

    @DeleteMapping("/{id}")
    public void eliminarFavorito(@PathVariable Long id, HttpServletRequest httpRequest) {
        String authorizationHeader = httpRequest.getHeader("Authorization");
        favoritosService.eliminarFavorito(id, authorizationHeader);
    }
}