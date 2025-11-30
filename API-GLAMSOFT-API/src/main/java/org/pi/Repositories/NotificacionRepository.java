package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Notificacion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones de persistencia
 * de la entidad {@link Notificacion} en la base de datos.
 * Maneja la creación, lectura y actualización del estado de las notificaciones de los usuarios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class NotificacionRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Notificacion}.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link Notificacion} completamente poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Notificacion mapResultSetToNotificacion(ResultSet rs) throws SQLException {
        Notificacion notificacion = new Notificacion();
        notificacion.setIdNotificacion(rs.getInt("id_notificacion"));
        notificacion.setIdUsuario(rs.getInt("id_usuario"));
        notificacion.setTipo(rs.getString("tipo"));
        notificacion.setTitulo(rs.getString("titulo"));
        notificacion.setMensaje(rs.getString("mensaje"));
        // El campo id_cita es un Integer y se recupera directamente
        notificacion.setIdCita(rs.getInt("id_cita"));
        if (rs.wasNull()) { // Maneja el caso en que id_cita sea NULL en la BD
            notificacion.setIdCita(null);
        }
        notificacion.setLeida(rs.getBoolean("leida"));
        notificacion.setFechaCreacion(rs.getTimestamp("fecha_creacion").toLocalDateTime());
        return notificacion;
    }

    /**
     * Guarda una nueva notificación en la base de datos.
     * La fecha de creación (`fecha_creacion`) se genera automáticamente en la BD.
     *
     * @param notificacion El objeto {@link Notificacion} a guardar (sin ID).
     * @throws SQLException Si ocurre un error al insertar en la base de datos.
     */
    public void save(Notificacion notificacion) throws SQLException {
        String sql = "INSERT INTO notificacion (id_usuario, tipo, titulo, mensaje, id_cita) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, notificacion.getIdUsuario());
            stmt.setString(2, notificacion.getTipo());
            stmt.setString(3, notificacion.getTitulo());
            stmt.setString(4, notificacion.getMensaje());
            stmt.setObject(5, notificacion.getIdCita()); // Usa setObject para manejar Integer/NULL
            stmt.executeUpdate();
        }
    }

    /**
     * Recupera todas las notificaciones dirigidas a un usuario específico, ordenadas por fecha de creación descendente.
     *
     * @param idUsuario El ID del usuario cuyas notificaciones se desean recuperar.
     * @return Una {@link List} de objetos {@link Notificacion}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Notificacion> findByUsuarioId(int idUsuario) throws SQLException {
        List<Notificacion> notificaciones = new ArrayList<>();
        String sql = "SELECT * FROM notificacion WHERE id_usuario = ? ORDER BY fecha_creacion DESC";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    notificaciones.add(mapResultSetToNotificacion(rs));
                }
            }
        }
        return notificaciones;
    }

    /**
     * Marca una notificación específica como leída.
     *
     * @param idNotificacion El ID de la notificación a marcar.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean marcarComoLeida(int idNotificacion) throws SQLException {
        String sql = "UPDATE notificacion SET leida = TRUE WHERE id_notificacion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idNotificacion);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Cuenta el número total de notificaciones no leídas para un usuario específico.
     *
     * @param idUsuario El ID del usuario.
     * @return El número de notificaciones no leídas.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public int countNoLeidas(int idUsuario) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notificacion WHERE id_usuario = ? AND leida = FALSE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
}