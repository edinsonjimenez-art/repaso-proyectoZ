package com.comunidad.gateway.dto.comunidad;

import java.util.List;
import java.util.Map;

public record AutoridadEstadisticasResponseDTO(
        Integer total_autoridades,
        Map<String, Integer> por_nivel,
        Map<String, CuotaGeneroDTO> cuota_genero,
        Map<String, String> proxima_eleccion_por_nivel,
        List<VenceProntoDTO> vencen_pronto
) {
    public record CuotaGeneroDTO(
            Integer total,
            Integer mujeres,
            Integer hombres,
            Integer otros,
            Double porcentaje_mujeres,
            Double porcentaje_hombres,
            Boolean cumple_cuota_30
    ) {
    }

    public record VenceProntoDTO(
            Long id,
            String cargo,
            String periodo_fin,
            String nivel_gobierno,
            Integer dias_restantes
    ) {
    }
}