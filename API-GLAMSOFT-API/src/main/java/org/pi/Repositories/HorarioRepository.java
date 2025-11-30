package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Horario;
import org.pi.dto.HorarioDTO;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad {@link Horario} en la base de datos.
 * Maneja la creación de bloques de horario y su asociación con los estilistas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class HorarioRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link HorarioDTO}.
     * Este método puede incluir información detallada del estilista si las columnas están presentes.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link HorarioDTO} poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private HorarioDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        HorarioDTO dto = new HorarioDTO();
        dto.setIdHorario(rs.getInt("id_horario"));
        dto.setDia(rs.getString("dia_semana"));
        dto.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
        dto.setHoraFin(rs.getTime("hora_fin").toLocalTime());

        if (hasColumn(rs, "id_estilista")) {
            HorarioDTO.EstilistaDTO estilista = new HorarioDTO.EstilistaDTO();
            estilista.setIdEstilista(rs.getInt("id_estilista"));
            estilista.setNombre(rs.getString("nombre_estilista"));
            dto.setEstilista(estilista);
        }
        return dto;
    }

    /**
     * Recupera todos los bloques de horario activos, incluyendo el estilista asociado (si lo hay).
     *
     * @return Una {@link List} de objetos {@link HorarioDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<HorarioDTO> findAll() throws SQLException {
        List<HorarioDTO> horarios = new ArrayList<>();
        String sql = "SELECT h.*, e.id_empleado as id_estilista, e.nombre as nombre_estilista " +
                "FROM horario h " +
                "LEFT JOIN estilista_horario eh ON h.id_horario = eh.id_horario " +
                "LEFT JOIN empleado e ON eh.id_estilista = e.id_empleado " +
                "WHERE h.activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                horarios.add(mapResultSetToDTO(rs));
            }
        }
        return horarios;
    }

    /**
     * Busca un bloque de horario específico por su identificador único.
     *
     * @param id El ID del horario a buscar.
     * @return El objeto {@link HorarioDTO} si se encuentra y está activo, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public HorarioDTO findById(int id) throws SQLException {
        String sql = "SELECT h.*, e.id_empleado as id_estilista, e.nombre as nombre_estilista " +
                "FROM horario h " +
                "LEFT JOIN estilista_horario eh ON h.id_horario = eh.id_horario " +
                "LEFT JOIN empleado e ON eh.id_estilista = e.id_empleado " +
                "WHERE h.id_horario = ? AND h.activo = TRUE";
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
     * Guarda un nuevo bloque de horario y lo asocia inmediatamente con un estilista específico en una transacción.
     * 1. Inserta el {@link Horario} en la tabla `horario` y obtiene el ID.
     * 2. Inserta la relación en la tabla intermedia `estilista_horario`.
     *
     * @param horario El objeto {@link Horario} a guardar.
     * @param idEstilista El ID del estilista con el que se asociará este horario.
     * @return El objeto {@link Horario} con el ID generado.
     * @throws SQLException Si ocurre un error en la transacción o el acceso a la BD.
     */
    public Horario save(Horario horario, int idEstilista) throws SQLException {
        String sqlHorario = "INSERT INTO horario(dia_semana, hora_inicio, hora_fin) VALUES(?,?,?)";
        String sqlRelacion = "INSERT INTO estilista_horario(id_estilista, id_horario) VALUES(?,?)";

        try (Connection conn = DBconfig.getDataSource().getConnection()) {
            try {
                conn.setAutoCommit(false);

                // 1. Crear Horario
                try (PreparedStatement stmtHorario = conn.prepareStatement(sqlHorario, Statement.RETURN_GENERATED_KEYS)) {
                    stmtHorario.setString(1, horario.getDiaSemana());
                    stmtHorario.setTime(2, Time.valueOf(horario.getHoraInicio()));
                    stmtHorario.setTime(3, Time.valueOf(horario.getHoraFin()));
                    if (stmtHorario.executeUpdate() > 0) {
                        try (ResultSet rs = stmtHorario.getGeneratedKeys()) {
                            if (rs.next()) horario.setIdHorario(rs.getInt(1));
                        }
                    } else {
                        throw new SQLException("No se pudo guardar el horario.");
                    }
                }

                // 2. Crear Relación
                try (PreparedStatement stmtRelacion = conn.prepareStatement(sqlRelacion)) {
                    stmtRelacion.setInt(1, idEstilista);
                    stmtRelacion.setInt(2, horario.getIdHorario());
                    stmtRelacion.executeUpdate();
                }

                conn.commit();
                return horario;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    /**
     * Actualiza las horas de inicio y fin de un bloque de horario existente.
     *
     * @param horario El objeto {@link Horario} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Horario horario) throws SQLException {
        String sql = "UPDATE horario SET hora_inicio = ?, hora_fin = ? WHERE id_horario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTime(1, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(2, Time.valueOf(horario.getHoraFin()));
            stmt.setInt(3, horario.getIdHorario());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de un bloque de horario, marcándolo como inactivo.
     *
     * @param id El ID del horario a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE horario SET activo = FALSE WHERE id_horario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Método auxiliar para verificar si una columna existe en el {@link ResultSet}.
     * Útil para consultas que devuelven proyecciones variables de datos.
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