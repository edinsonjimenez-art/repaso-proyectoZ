package com.comunidad.gateway.dto.content.baja;

public record SolicitudBajaResponseDTO(
        Long id,
        Long usuario,
        String usuario_email,
        String usuario_nombre,
        String motivo,
        String estado,
        String fecha_solicitud,
        String fecha_revision,
        Long revisado_por,
        String notas_admin
) {
}