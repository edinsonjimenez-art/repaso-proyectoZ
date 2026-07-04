package com.comunidad.gateway.dto.donaciones;

public record IniciarDonacionResponseDTO(
        Long donation_id,
        String public_key,
        String monto,
        String moneda,
        String env,
        String status
) {
}