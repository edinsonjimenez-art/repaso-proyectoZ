package com.comunidad.gateway.mensajeria.controller;

import com.comunidad.gateway.mensajeria.dto.MarcarLeidoRequestDTO;
import com.comunidad.gateway.mensajeria.dto.MensajeRequestDTO;
import com.comunidad.gateway.mensajeria.dto.MensajeResponseDTO;
import com.comunidad.gateway.mensajeria.service.MensajeService;
import com.comunidad.gateway.util.AuthHeaderUtil;
import com.comunidad.gateway.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    private final MensajeService mensajeService;

    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @PostMapping
    public MensajeResponseDTO enviarMensaje(
            @Valid @RequestBody MensajeRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.enviarMensaje(usuarioId, request);
    }

    @GetMapping
    public List<MensajeResponseDTO> listarMisMensajes(HttpServletRequest httpRequest) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.listarMisMensajes(usuarioId);
    }

    /** GET /api/mensajes/conversacion/{otroUsuarioId} — historial completo de un chat. */
    @GetMapping("/conversacion/{otroUsuarioId}")
    public List<MensajeResponseDTO> obtenerConversacion(
            @PathVariable Long otroUsuarioId,
            HttpServletRequest httpRequest
    ) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.obtenerConversacion(usuarioId, otroUsuarioId);
    }

    /**
     * GET /api/mensajes/conversacion/{otroUsuarioId}/nuevos?desde=2026-06-30T10:00:00
     * Polling: Android llama esto cada pocos segundos con el timestamp
     * del último mensaje que ya tiene, para traer solo lo nuevo.
     */
    @GetMapping("/conversacion/{otroUsuarioId}/nuevos")
    public List<MensajeResponseDTO> obtenerMensajesNuevos(
            @PathVariable Long otroUsuarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            HttpServletRequest httpRequest
    ) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.obtenerMensajesNuevos(usuarioId, otroUsuarioId, desde);
    }

    @GetMapping("/{id}")
    public MensajeResponseDTO obtenerPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.obtenerPorId(id, usuarioId);
    }

    @PatchMapping("/{id}")
    public MensajeResponseDTO marcarLeido(
            @PathVariable Long id,
            @Valid @RequestBody MarcarLeidoRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return mensajeService.marcarLeido(id, usuarioId, request.leido());
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, HttpServletRequest httpRequest) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        mensajeService.eliminar(id, usuarioId);
    }

    @GetMapping("/no-leidos-count")
    public Map<String, Long> contarNoLeidos(HttpServletRequest httpRequest) {
        Long usuarioId = obtenerUsuarioId(httpRequest);
        return Map.of("count", mensajeService.contarNoLeidos(usuarioId));
    }

    private Long obtenerUsuarioId(HttpServletRequest request) {
        String bearerToken = AuthHeaderUtil.getBearerToken(request);
        return JwtUtil.extraerUsuarioId(bearerToken);
    }

    @GetMapping("/usuarios/buscar")
    public ResponseEntity<?> buscarUsuarios(
            @RequestParam String q,
            HttpServletRequest request
    ) {
        String auth = request.getHeader("Authorization");
        return ResponseEntity.ok(mensajeService.buscarUsuarios(q, auth));
    }
}