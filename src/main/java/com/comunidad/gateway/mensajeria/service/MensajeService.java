package com.comunidad.gateway.mensajeria.service;

import com.comunidad.gateway.mensajeria.dto.MensajeRequestDTO;
import com.comunidad.gateway.mensajeria.dto.MensajeResponseDTO;
import com.comunidad.gateway.mensajeria.entity.Mensaje;
import com.comunidad.gateway.mensajeria.exception.MensajeNoPermitidoException;
import com.comunidad.gateway.mensajeria.repository.MensajeRepository;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MensajeService {

    private final MensajeRepository mensajeRepository;
    private final WebClient djangoWebClient;

    public MensajeService(
            MensajeRepository mensajeRepository,
            WebClient djangoWebClient
    ) {
        this.mensajeRepository = mensajeRepository;
        this.djangoWebClient = djangoWebClient;
    }

    public MensajeResponseDTO enviarMensaje(Long remitenteId, MensajeRequestDTO request) {
        if (remitenteId.equals(request.destinatarioId())) {
            throw new MensajeNoPermitidoException("No puedes enviarte un mensaje a ti mismo.");
        }
        Mensaje mensaje = new Mensaje(remitenteId, request.destinatarioId(), request.contenido());
        Mensaje guardado = mensajeRepository.save(mensaje);
        return toResponseDTO(guardado);
    }

    public List<MensajeResponseDTO> listarMisMensajes(Long usuarioId) {
        return mensajeRepository.findTodosMisMensajes(usuarioId)
                .stream().map(this::toResponseDTO).toList();
    }

    public List<MensajeResponseDTO> obtenerConversacion(Long usuarioId, Long otroUsuarioId) {
        return mensajeRepository.findConversacion(usuarioId, otroUsuarioId)
                .stream().map(this::toResponseDTO).toList();
    }

    public List<MensajeResponseDTO> obtenerMensajesNuevos(
            Long usuarioId, Long otroUsuarioId, LocalDateTime desde) {
        return mensajeRepository.findConversacionDesde(usuarioId, otroUsuarioId, desde)
                .stream().map(this::toResponseDTO).toList();
    }

    public MensajeResponseDTO obtenerPorId(Long mensajeId, Long usuarioId) {
        Mensaje mensaje = buscarYValidarAcceso(mensajeId, usuarioId);
        return toResponseDTO(mensaje);
    }

    public MensajeResponseDTO marcarLeido(Long mensajeId, Long usuarioId, Boolean leido) {
        Mensaje mensaje = mensajeRepository.findById(mensajeId)
                .orElseThrow(() -> new MensajeNoPermitidoException("Mensaje no encontrado."));
        if (!mensaje.getDestinatarioId().equals(usuarioId)) {
            throw new MensajeNoPermitidoException("Solo el destinatario puede marcar el mensaje como leído.");
        }
        mensaje.setLeido(leido);
        return toResponseDTO(mensajeRepository.save(mensaje));
    }

    public void eliminar(Long mensajeId, Long usuarioId) {
        Mensaje mensaje = buscarYValidarAcceso(mensajeId, usuarioId);
        mensajeRepository.delete(mensaje);
    }

    public long contarNoLeidos(Long usuarioId) {
        return mensajeRepository.countByDestinatarioIdAndLeidoFalse(usuarioId);
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> buscarUsuarios(String q, String auth) {
        Map<String, Object> resultado = djangoWebClient.get()
                .uri("/api/v1/buscar/?q=" + q)
                .headers(h -> {
                    if (auth != null) h.set("Authorization", auth);
                })
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();

        List<Map<String, Object>> usuarios = new ArrayList<>();
        if (resultado == null) return usuarios;

        Map<String, Object> resultados = (Map<String, Object>) resultado.get("resultados");
        if (resultados == null) return usuarios;

        List<Map<String, Object>> autoridades =
                (List<Map<String, Object>>) resultados.get("autoridades");

        if (autoridades != null) {
            for (Map<String, Object> a : autoridades) {
                Map<String, Object> usuario = new HashMap<>();

                Object id = a.get("id");
                String nombreCompleto = (String) a.get("nombre_completo");
                String email = (String) a.getOrDefault("email_institucional", "");
                String cargo = (String) a.get("cargo_tipo_display");

                String iniciales = "";
                if (nombreCompleto != null && !nombreCompleto.isEmpty()) {
                    String[] partes = nombreCompleto.trim().split(" ");
                    if (partes.length >= 2) {
                        iniciales = "" + partes[0].charAt(0) + partes[1].charAt(0);
                    } else {
                        iniciales = "" + partes[0].charAt(0);
                    }
                    iniciales = iniciales.toUpperCase();
                }

                usuario.put("id", id);
                usuario.put("nombre_completo", nombreCompleto);
                usuario.put("email", email);
                usuario.put("tipo_usuario", cargo);
                usuario.put("iniciales", iniciales);
                usuarios.add(usuario);
            }
        }

        return usuarios;
    }

    private Mensaje buscarYValidarAcceso(Long mensajeId, Long usuarioId) {
        Mensaje mensaje = mensajeRepository.findById(mensajeId)
                .orElseThrow(() -> new MensajeNoPermitidoException("Mensaje no encontrado."));
        boolean esParticipante = mensaje.getRemitenteId().equals(usuarioId)
                || mensaje.getDestinatarioId().equals(usuarioId);
        if (!esParticipante) {
            throw new MensajeNoPermitidoException("No tienes permiso para acceder a este mensaje.");
        }
        return mensaje;
    }

    private MensajeResponseDTO toResponseDTO(Mensaje mensaje) {
        return new MensajeResponseDTO(
                mensaje.getId(),
                mensaje.getRemitenteId(),
                mensaje.getDestinatarioId(),
                mensaje.getContenido(),
                mensaje.getFecha(),
                mensaje.getLeido()
        );
    }
}