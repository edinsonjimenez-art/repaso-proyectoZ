package com.comunidad.gateway.dto.donaciones;

import java.util.Map;

public record EstadisticasDonacionesResponseDTO(
        String total_recaudado,
        Integer cantidad_donaciones,
        Integer donantes_unicos,
        String promedio_donacion,
        String ultima_donacion,
        Map<String, String> por_destinatario
) {
}