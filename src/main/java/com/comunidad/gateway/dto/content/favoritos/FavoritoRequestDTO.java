package com.comunidad.gateway.dto.content.favoritos;

public record FavoritoRequestDTO(
        String tipo,
        Long noticia,
        Long evento
) {
}