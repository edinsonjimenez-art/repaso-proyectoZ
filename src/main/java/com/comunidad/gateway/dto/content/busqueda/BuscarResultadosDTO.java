package com.comunidad.gateway.dto.content.busqueda;

import com.comunidad.gateway.dto.content.NoticiaResponseDTO;
import com.comunidad.gateway.dto.content.EventoResponseDTO;
import com.comunidad.gateway.dto.comunidad.AutoridadResponseDTO;
import java.util.List;

public record BuscarResultadosDTO(
        List<NoticiaResponseDTO> noticias,
        List<EventoResponseDTO> eventos,
        List<AutoridadResponseDTO> autoridades
) {
}