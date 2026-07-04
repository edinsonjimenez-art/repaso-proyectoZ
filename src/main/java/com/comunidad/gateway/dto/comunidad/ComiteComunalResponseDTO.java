package com.comunidad.gateway.dto.comunidad;

public record ComiteComunalResponseDTO(
        Long id,
        String nombre,
        String tipo,
        String tipo_display,
        String nivel,
        String nivel_display,
        String descripcion,
        Long presidente,
        ComiteMiembroDTO presidente_info,
        Long secretario,
        ComiteMiembroDTO secretario_info,
        Long vocal,
        ComiteMiembroDTO vocal_info,
        String fecha_constitucion,
        String periodo_inicio,
        String periodo_fin,
        Boolean activo,
        String acta_pdf,
        String acta_url,
        Integer tiempo_restante
) {
}