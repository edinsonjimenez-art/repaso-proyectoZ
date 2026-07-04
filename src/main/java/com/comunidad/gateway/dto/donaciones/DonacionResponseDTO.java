package com.comunidad.gateway.dto.donaciones;

public record DonacionResponseDTO(
        Long id,
        Long usuario,
        String nombre_donante,
        String email_donante,
        String documento_donante,
        String monto,
        String moneda,
        String mensaje,
        Boolean anonima,
        String destinatario,
        String estado,
        String estado_detalle,
        Long mp_payment_id,
        String mp_status,
        String mp_status_detail,
        String mp_payment_method,
        String mp_payment_type,
        Integer mp_installments,
        String ip_origen,
        String user_agent,
        String created_at,
        String updated_at,
        String aprobado_at,
        String reembolsado_at,
        String nombre_display,
        String email_display,
        Boolean es_anonima,
        Boolean esta_aprobada
) {
}