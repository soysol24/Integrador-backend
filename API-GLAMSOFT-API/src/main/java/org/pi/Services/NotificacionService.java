package org.pi.Services;

import org.pi.Models.Notificacion;
import org.pi.Repositories.NotificacionRepository;
import org.pi.dto.NotificacionDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de lógica de negocio encargado de gestionar el ciclo de vida y la lectura
 * de las {@link Notificacion}es.
 * Esta capa centraliza la creación de alertas del sistema, la consulta por usuario
 * y la gestión del estado "leída/no leída".
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class NotificacionService {

    /** Repositorio utilizado para acceder a los datos de las notificaciones en la base de datos. */
    private final NotificacionRepository notificacionRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Notificaciones.
     *
     * @param notificacionRepository Instancia del {@link NotificacionRepository} a utilizar.
     */
    public NotificacionService(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    /**
     * Convierte un objeto {@link Notificacion} (Modelo) a un objeto {@link NotificacionDTO} (Transferencia de Datos).
     *
     * @param notificacion El objeto Modelo a convertir.
     * @return El DTO poblado con los datos de la notificación.
     */
    private NotificacionDTO toDTO(Notificacion notificacion) {
        NotificacionDTO dto = new NotificacionDTO();
        dto.setIdNotificacion(notificacion.getIdNotificacion());
        dto.setIdUsuario(notificacion.getIdUsuario());
        dto.setTipo(notificacion.getTipo());
        dto.setTitulo(notificacion.getTitulo());
        dto.setMensaje(notificacion.getMensaje());
        dto.setIdCita(notificacion.getIdCita());
        dto.setLeida(notificacion.isLeida());
        dto.setFechaCreacion(notificacion.getFechaCreacion());
        return dto;
    }

    /**
     * Recupera todas las notificaciones de un usuario específico, ordenadas por fecha, y las convierte a DTOs.
     *
     * @param idUsuario El ID del usuario.
     * @return Una {@link List} de objetos {@link NotificacionDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<NotificacionDTO> getNotificacionesByUsuario(int idUsuario) throws SQLException {
        return notificacionRepository.findByUsuarioId(idUsuario).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Marca una notificación específica como leída en la base de datos.
     *
     * @param idNotificacion El ID de la notificación a marcar.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean marcarComoLeida(int idNotificacion) throws SQLException {
        return notificacionRepository.marcarComoLeida(idNotificacion);
    }

    /**
     * Cuenta el número total de notificaciones no leídas para un usuario específico.
     *
     * @param idUsuario El ID del usuario.
     * @return El número de notificaciones no leídas.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public int contarNoLeidas(int idUsuario) throws SQLException {
        return notificacionRepository.countNoLeidas(idUsuario);
    }

    /**
     * Guarda una nueva notificación en la base de datos.
     * Este es el método principal utilizado por otros servicios (e.g., {@link CitaService})
     * para emitir alertas del sistema.
     *
     * @param notificacion El objeto {@link Notificacion} a guardar.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public void crearNotificacion(Notificacion notificacion) throws SQLException {
        notificacionRepository.save(notificacion);
    }
}