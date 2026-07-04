package com.comunidad.gateway.mensajeria.repository;

import com.comunidad.gateway.mensajeria.entity.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    /**
     * Todos los mensajes donde el usuario es remitente O destinatario,
     * ordenados del más reciente al más antiguo.
     */
    @Query("SELECT m FROM Mensaje m " +
           "WHERE m.remitenteId = :usuarioId OR m.destinatarioId = :usuarioId " +
           "ORDER BY m.fecha DESC")
    List<Mensaje> findTodosMisMensajes(@Param("usuarioId") Long usuarioId);

    /**
     * Conversación entre dos usuarios específicos (ambas direcciones),
     * ordenada del más antiguo al más reciente (orden natural de chat).
     */
    @Query("SELECT m FROM Mensaje m " +
           "WHERE (m.remitenteId = :usuarioId AND m.destinatarioId = :otroUsuarioId) " +
           "   OR (m.remitenteId = :otroUsuarioId AND m.destinatarioId = :usuarioId) " +
           "ORDER BY m.fecha ASC")
    List<Mensaje> findConversacion(
            @Param("usuarioId") Long usuarioId,
            @Param("otroUsuarioId") Long otroUsuarioId
    );

    /**
     * Para el polling: mensajes nuevos en una conversación desde un
     * timestamp dado. Android pregunta "¿hay algo después de X?".
     */
    @Query("SELECT m FROM Mensaje m " +
           "WHERE ((m.remitenteId = :usuarioId AND m.destinatarioId = :otroUsuarioId) " +
           "   OR (m.remitenteId = :otroUsuarioId AND m.destinatarioId = :usuarioId)) " +
           "   AND m.fecha > :desde " +
           "ORDER BY m.fecha ASC")
    List<Mensaje> findConversacionDesde(
            @Param("usuarioId") Long usuarioId,
            @Param("otroUsuarioId") Long otroUsuarioId,
            @Param("desde") LocalDateTime desde
    );

    /** Contador de mensajes no leídos (para el badge de notificación). */
    long countByDestinatarioIdAndLeidoFalse(Long destinatarioId);
}