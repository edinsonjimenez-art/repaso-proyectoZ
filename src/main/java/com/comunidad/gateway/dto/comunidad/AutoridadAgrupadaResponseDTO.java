package com.comunidad.gateway.dto.comunidad;

import java.util.List;
import java.util.Map;

public record AutoridadAgrupadaResponseDTO(
        Map<String, List<AutoridadResponseDTO>> niveles,
        List<String> orden_niveles,
        Map<String, String> labels_niveles
) {
}