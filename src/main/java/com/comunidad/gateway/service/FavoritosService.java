package com.comunidad.gateway.service;

import com.comunidad.gateway.client.FavoritosClient;
import com.comunidad.gateway.dto.PagedResponseDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoRequestDTO;
import com.comunidad.gateway.dto.content.favoritos.FavoritoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoritosService {

    private final FavoritosClient favoritosClient;

    public PagedResponseDTO<List<FavoritoResponseDTO>> obtenerFavoritos(String authorizationHeader, String tipo) {
        return favoritosClient.obtenerFavoritos(authorizationHeader, tipo);
    }

    public FavoritoResponseDTO agregarFavorito(FavoritoRequestDTO request, String authorizationHeader) {
        return favoritosClient.agregarFavorito(request, authorizationHeader);
    }

    public void eliminarFavorito(Long id, String authorizationHeader) {
        favoritosClient.eliminarFavorito(id, authorizationHeader);
    }
}