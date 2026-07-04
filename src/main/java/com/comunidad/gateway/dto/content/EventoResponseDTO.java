package com.comunidad.gateway.dto.content;

import java.util.List;
import java.util.Map;

public record EventoResponseDTO(
        Long id,
        String titulo,
        String descripcion,
        String fecha,
        String fecha_evento,
        String lugar,
        String ubicacion,
        String imagen_url,
        List<MultimediaResponseDTO> multimedia,
        Map<String, Integer> total_reacciones,
        Integer total_comentarios,
        Long vistas,
        Long categoria,
        String categoria_nombre
) {
}