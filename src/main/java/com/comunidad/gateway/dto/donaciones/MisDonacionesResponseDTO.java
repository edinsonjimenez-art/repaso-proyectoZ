package com.comunidad.gateway.dto.donaciones;

import java.util.List;

public record MisDonacionesResponseDTO(
        Integer count,
        List<DonacionResponseDTO> results
) {
}