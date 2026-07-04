package com.comunidad.gateway.dto.content.relacionados;

import java.util.List;

public record GrupoRelacionadoDTO<T>(
        CategoriaGrupoDTO categoria,
        String label,
        List<T> items
) {
}