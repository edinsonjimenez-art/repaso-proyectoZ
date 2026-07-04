package com.comunidad.gateway.dto.content.relacionados;

import java.util.List;

public record RelacionadosResponseDTO<T>(
        List<GrupoRelacionadoDTO<T>> grupos
) {
}