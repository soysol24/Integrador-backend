package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Comentario;
import org.pi.dto.ComentarioDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad {@link Comentario} en la base de datos.
 * Las consultas de lectura devuelven la información en formato de Data Transfer Object (DTO).
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ComentarioRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link ComentarioDTO}.
     * Este método puede manejar diferentes proyecciones de datos dependiendo de las columnas presentes
     * en el ResultSet (e.g., incluir datos del cliente o de la cita).
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link ComentarioDTO} poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private ComentarioDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        ComentarioDTO dto = new ComentarioDTO();
        dto.setIdComentario(rs.getInt("id_comentario"));
        dto.setContenido(rs.getString("comentario"));
        dto.setFecha(rs.getTimestamp("fecha_comentario").toLocalDateTime());

        if (hasColumn(rs, "nombre_cliente")) {
            ComentarioDTO.ClienteDTO cliente = new ComentarioDTO.ClienteDTO();
            cliente.setIdCliente(rs.getInt("id_cliente"));
            cliente.setNombre(rs.getString("nombre_cliente"));
            dto.setCliente(cliente);
        }

        if (hasColumn(rs, "id_cita_fk")) {
            ComentarioDTO.CitaDTO cita = new ComentarioDTO.CitaDTO();
            cita.setIdCita(rs.getInt("id_cita_fk"));
            if(hasColumn(rs, "nombre_servicio")) {
                cita.setServicio(rs.getString("nombre_servicio"));
            }
            dto.setCita(cita);
        }

        return dto;
    }

    /**
     * Recupera todos los comentarios activos, incluyendo el nombre del cliente asociado.
     *
     * @return Una {@link List} de objetos {@link ComentarioDTO} ordenados por fecha descendente.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<ComentarioDTO> findAll() throws SQLException {
        List<ComentarioDTO> comentarios = new ArrayList<>();
        String sql = "SELECT c.id_comentario, c.comentario, c.fecha_comentario, c.id_cliente, u.nombre AS nombre_cliente " +
                "FROM comentario c " +
                "JOIN usuario u ON c.id_cliente = u.id_usuario " +
                "WHERE c.activo = TRUE ORDER BY c.fecha_comentario DESC";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                comentarios.add(mapResultSetToDTO(rs));
            }
        }
        return comentarios;
    }

    /**
     * Busca un comentario específico por su identificador único.
     *
     * @param id El ID del comentario a buscar.
     * @return El objeto {@link ComentarioDTO} si se encuentra y está activo, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public ComentarioDTO findById(int id) throws SQLException {
        String sql = "SELECT c.id_comentario, c.comentario, c.fecha_comentario, c.id_cliente, u.nombre AS nombre_cliente " +
                "FROM comentario c " +
                "JOIN usuario u ON c.id_cliente = u.id_usuario " +
                "WHERE c.id_comentario = ? AND c.activo = TRUE";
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
     * Recupera todos los comentarios realizados por un cliente específico,
     * incluyendo la cita asociada y los servicios de esa cita.
     *
     * @param idCliente El ID del cliente cuyos comentarios se desean buscar.
     * @return Una {@link List} de objetos {@link ComentarioDTO} del cliente.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<ComentarioDTO> findByCliente(int idCliente) throws SQLException {
        List<ComentarioDTO> comentarios = new ArrayList<>();
        String sql = "SELECT c.id_comentario, c.comentario, c.fecha_comentario, c.id_cita as id_cita_fk, " +
                "(SELECT GROUP_CONCAT(s.nombre_servicio SEPARATOR ', ') FROM cita_servicio cs JOIN servicio s ON cs.id_servicio = s.id_servicio WHERE cs.id_cita = c.id_cita) as nombre_servicio " +
                "FROM comentario c " +
                "WHERE c.id_cliente = ? AND c.activo = TRUE ORDER BY c.fecha_comentario DESC";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCliente);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    comentarios.add(mapResultSetToDTO(rs));
                }
            }
        }
        return comentarios;
    }

    /**
     * Guarda un nuevo comentario en la base de datos.
     *
     * @param comentario El objeto {@link Comentario} a guardar.
     * @return El objeto {@link Comentario} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error en la base de datos o no se pudo generar la clave.
     */
    public Comentario save(Comentario comentario) throws SQLException {
        String sql = "INSERT INTO comentario(comentario, id_cita, id_cliente) VALUES(?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, comentario.getComentario());
            stmt.setInt(2, comentario.getIdCita());
            stmt.setInt(3, comentario.getIdCliente());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        comentario.setIdComentario(rs.getInt(1));
                        return comentario;
                    }
                }
            }
            throw new SQLException("No se pudo guardar el comentario.");
        }
    }

    /**
     * Actualiza el contenido del comentario existente.
     *
     * @param comentario El objeto {@link Comentario} con el nuevo contenido y el ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Comentario comentario) throws SQLException {
        String sql = "UPDATE comentario SET comentario = ? WHERE id_comentario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, comentario.getComentario());
            stmt.setInt(2, comentario.getIdComentario());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de un comentario, marcándolo como inactivo.
     *
     * @param id El ID del comentario a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE comentario SET activo = FALSE WHERE id_comentario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Método auxiliar para verificar si una columna existe en el {@link ResultSet}.
     * Esto es útil para consultas que devuelven proyecciones variables de datos.
     *
     * @param rs El resultado de la consulta SQL.
     * @param columnName El nombre de la columna a buscar.
     * @return {@code true} si la columna existe, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error al acceder a los metadatos.
     */
    private boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData rsmd = rs.getMetaData();
        int columns = rsmd.getColumnCount();
        for (int x = 1; x <= columns; x++) {
            if (columnName.equalsIgnoreCase(rsmd.getColumnLabel(x))) {
                return true;
            }
        }
        return false;
    }
}