package com.comunidad.gateway.dto.notificaciones;

public record NotificacionResponseDTO(
        Long id,
        String titulo,
        String mensaje,
        Long destinatario,
        String destinatario_email,
        String fecha,
        Boolean leido,
        String tipo,
        String tipo_display,
        String url_destino,
        String referencia_tipo,
        String referencia_tipo_display,
        Long referencia_id
) {
}