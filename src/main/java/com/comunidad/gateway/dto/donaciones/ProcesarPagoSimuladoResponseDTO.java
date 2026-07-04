package com.comunidad.gateway.dto.donaciones;

public record ProcesarPagoSimuladoResponseDTO(
        Long donation_id,
        String status,
        String status_detail,
        Long sim_payment_id,
        String monto,
        String ultimos_4,
        String tipo_tarjeta
) {
}