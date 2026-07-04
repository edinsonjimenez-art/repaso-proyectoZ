package com.comunidad.gateway.dto.content.busqueda;

public record BuscarResponseDTO(
        String query,
        Integer total,
        BuscarResultadosDTO resultados
) {
}