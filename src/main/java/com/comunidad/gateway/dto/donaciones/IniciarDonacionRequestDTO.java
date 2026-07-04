package com.comunidad.gateway.dto.donaciones;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record IniciarDonacionRequestDTO(
        @NotNull @DecimalMin(value = "1.00", message = "El monto mínimo es S/ 1.00")
        BigDecimal monto,
        String mensaje,
        Boolean anonima,
        String destinatario,
        String nombre_donante,
        String email_donante,
        String documento_donante
) {
}