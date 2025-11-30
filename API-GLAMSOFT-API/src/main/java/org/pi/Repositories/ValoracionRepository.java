package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Valoracion;
import org.pi.dto.ValoracionDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad {@link Valoracion} en la base de datos.
 * Maneja la persistencia de las calificaciones y reseñas post-servicio.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ValoracionRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link ValoracionDTO}.
     * Este método incluye la información detallada del cliente y del servicio asociado.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link ValoracionDTO} poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private ValoracionDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        ValoracionDTO dto = new ValoracionDTO();
        dto.setIdValoracion(rs.getInt("id_valoracion"));
        dto.setCalificacion(rs.getBigDecimal("puntuacion"));
        dto.setComentario(rs.getString("comentario"));
        dto.setFecha(rs.getTimestamp("fecha_valoracion").toLocalDateTime());

        // Cliente
        ValoracionDTO.ClienteDTO cliente = new ValoracionDTO.ClienteDTO();
        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setNombre(rs.getString("nombre_cliente"));
        dto.setCliente(cliente);

        // Servicio
        ValoracionDTO.ServicioDTO servicio = new ValoracionDTO.ServicioDTO();
        servicio.setIdServicio(rs.getInt("id_servicio"));
        servicio.setNombre(rs.getString("nombre_servicio"));
        dto.setServicio(servicio);

        return dto;
    }

    /**
     * Recupera todas las valoraciones, incluyendo el nombre del cliente y el servicio calificado,
     * ordenadas por fecha de creación descendente.
     *
     * @return Una {@link List} de objetos {@link ValoracionDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<ValoracionDTO> findAll() throws SQLException {
        List<ValoracionDTO> valoraciones = new ArrayList<>();
        String sql = "SELECT v.*, u.nombre AS nombre_cliente, s.nombre_servicio " +
                "FROM valoracion v " +
                "JOIN usuario u ON v.id_cliente = u.id_usuario " +
                "JOIN servicio s ON v.id_servicio = s.id_servicio " +
                "ORDER BY v.fecha_valoracion DESC";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                valoraciones.add(mapResultSetToDTO(rs));
            }
        }
        return valoraciones;
    }

    /**
     * Busca una valoración específica por su identificador único.
     *
     * @param id El ID de la valoración a buscar.
     * @return El objeto {@link ValoracionDTO} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public ValoracionDTO findById(int id) throws SQLException {
        String sql = "SELECT v.*, u.nombre AS nombre_cliente, s.nombre_servicio " +
                "FROM valoracion v " +
                "JOIN usuario u ON v.id_cliente = u.id_usuario " +
                "JOIN servicio s ON v.id_servicio = s.id_servicio " +
                "WHERE v.id_valoracion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDTO(rs);
                }
            }
        }
        return null;
    }

    /**
     * Verifica si la cita asociada ya ha sido marcada como 'COMPLETADA', requisito para poder registrar una valoración.
     *
     * @param idCita El ID de la cita a verificar.
     * @return {@code true} si la cita está completada, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean isCitaCompletada(int idCita) throws SQLException {
        String sql = "SELECT 1 FROM cita WHERE id_cita = ? AND estado_cita = 'COMPLETADA'";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCita);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Guarda una nueva valoración en la base de datos.
     * Asigna el ID generado al objeto {@link Valoracion}.
     *
     * @param valoracion El objeto {@link Valoracion} a guardar.
     * @return El objeto {@link Valoracion} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Valoracion save(Valoracion valoracion) throws SQLException {
        String sql = "INSERT INTO valoracion(puntuacion, comentario, id_cita, id_cliente, id_servicio) VALUES(?,?,?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setBigDecimal(1, valoracion.getPuntuacion());
            stmt.setString(2, valoracion.getComentario());
            stmt.setInt(3, valoracion.getIdCita());
            stmt.setInt(4, valoracion.getIdCliente());
            stmt.setInt(5, valoracion.getIdServicio());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        valoracion.setIdValoracion(rs.getInt(1));
                        return valoracion;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la valoración.");
        }
    }

    /**
     * Actualiza la puntuación y el comentario de una valoración existente.
     *
     * @param valoracion El objeto {@link Valoracion} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Valoracion valoracion) throws SQLException {
        String sql = "UPDATE valoracion SET puntuacion = ?, comentario = ? WHERE id_valoracion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, valoracion.getPuntuacion());
            stmt.setString(2, valoracion.getComentario());
            stmt.setInt(3, valoracion.getIdValoracion());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina permanentemente una valoración por su identificador.
     *
     * @param id El ID de la valoración a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM valoracion WHERE id_valoracion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}