package com.comunidad.gateway.service;

import com.comunidad.gateway.client.ReaccionesClient;
import com.comunidad.gateway.dto.content.ReaccionRequestDTO;
import com.comunidad.gateway.dto.content.ReaccionResponseDTO;
import com.comunidad.gateway.dto.content.ReaccionToggleResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReaccionesService {

    private final ReaccionesClient reaccionesClient;
    private final ObjectMapper objectMapper;

    /**
     * Devuelve un Object porque Django puede responder dos shapes distintos:
     * - ReaccionResponseDTO (creó o actualizó la reacción)
     * - ReaccionToggleResponseDTO (eliminó la reacción, toggle-off)
     *
     * El Controller serializa el Object directamente a JSON, así que
     * Android recibe exactamente el shape correcto según el caso.
     */
    public Object reaccionar(ReaccionRequestDTO request, String authorizationHeader) {
        String rawJson = reaccionesClient.reaccionar(request, authorizationHeader);
        try {
            JsonNode node = objectMapper.readTree(rawJson);
            if (node.has("toggled")) {
                return objectMapper.treeToValue(node, ReaccionToggleResponseDTO.class);
            }
            return objectMapper.treeToValue(node, ReaccionResponseDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar respuesta de reacción: " + e.getMessage(), e);
        }
    }
}