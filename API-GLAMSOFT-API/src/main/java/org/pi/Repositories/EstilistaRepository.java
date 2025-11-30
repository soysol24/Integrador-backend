package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Estilista;
import org.pi.dto.EstilistaDTO;
import org.pi.dto.HorarioDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad {@link Estilista} en la base de datos.
 * Maneja consultas complejas que incluyen valoraciones, servicios y horarios asociados.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EstilistaRepository {

    /**
     * Recupera una lista de todos los estilistas activos, incluyendo su valoración promedio
     * y el número total de valoraciones.
     *
     * @return Una {@link List} de objetos {@link EstilistaDTO} detallados.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<EstilistaDTO> findAll() throws SQLException {
        List<EstilistaDTO> estilistas = new ArrayList<>();
        String sql = "SELECT " +
                "e.id_empleado, e.nombre, e.puesto AS especialidad, e.telefono, u.email, e.activo, " +
                "COALESCE(AVG(v.puntuacion), 0) AS valoracion_promedio, " +
                "COUNT(DISTINCT v.id_valoracion) AS total_valoraciones " +
                "FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "LEFT JOIN cita c ON e.id_empleado = c.id_estilista " +
                "LEFT JOIN valoracion v ON c.id_cita = v.id_cita " +
                "WHERE u.id_rol = 2 AND e.activo = TRUE " + // Rol Estilista = 2
                "GROUP BY e.id_empleado, e.nombre, e.puesto, e.telefono, u.email, e.activo";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                EstilistaDTO dto = new EstilistaDTO();
                dto.setIdEstilista(rs.getInt("id_empleado"));
                dto.setNombre(rs.getString("nombre"));
                dto.setEspecialidad(rs.getString("especialidad"));
                dto.setTelefono(rs.getString("telefono"));
                dto.setEmail(rs.getString("email"));
                dto.setActivo(rs.getBoolean("activo"));
                dto.setValoracionPromedio(rs.getDouble("valoracion_promedio"));
                dto.setTotalValoraciones(rs.getInt("total_valoraciones"));
                estilistas.add(dto);
            }
        }
        return estilistas;
    }

    /**
     * Busca un estilista por su identificador único de empleado (id_empleado),
     * incluyendo su valoración promedio y sus horarios.
     *
     * @param id El ID del estilista a buscar.
     * @return El objeto {@link EstilistaDTO} detallado, o {@code null} si no se encuentra.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public EstilistaDTO findById(int id) throws SQLException {
        EstilistaDTO dto = null;
        String sql = "SELECT " +
                "e.id_empleado, e.nombre, e.puesto AS especialidad, e.telefono, u.email, e.activo, " +
                "COALESCE(AVG(v.puntuacion), 0) AS valoracion_promedio " +
                "FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "LEFT JOIN cita c ON e.id_empleado = c.id_estilista " +
                "LEFT JOIN valoracion v ON c.id_cita = v.id_cita " +
                "WHERE e.id_empleado = ? AND u.id_rol = 2 " +
                "GROUP BY e.id_empleado";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    dto = new EstilistaDTO();
                    dto.setIdEstilista(rs.getInt("id_empleado"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setEspecialidad(rs.getString("especialidad"));
                    dto.setTelefono(rs.getString("telefono"));
                    dto.setEmail(rs.getString("email"));
                    dto.setActivo(rs.getBoolean("activo"));
                    dto.setValoracionPromedio(rs.getDouble("valoracion_promedio"));
                    // Llama al método auxiliar para obtener horarios
                    dto.setHorarios(findHorariosForEstilista(id, conn));
                }
            }
        }
        return dto;
    }

    /**
     * Recupera los horarios de trabajo de un estilista específico desde la tabla de relación.
     *
     * @param idEstilista El ID del estilista.
     * @param conn La conexión activa a la base de datos (para ser usada dentro de findById).
     * @return Una {@link List} de objetos {@link HorarioDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    private List<HorarioDTO> findHorariosForEstilista(int idEstilista, Connection conn) throws SQLException {
        List<HorarioDTO> horarios = new ArrayList<>();
        String sql = "SELECT h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM estilista_horario eh " +
                "JOIN horario h ON eh.id_horario = h.id_horario " +
                "WHERE eh.id_estilista = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    horarios.add(new HorarioDTO(
                            rs.getString("dia_semana"),
                            rs.getTime("hora_inicio").toLocalTime(),
                            rs.getTime("hora_fin").toLocalTime()
                    ));
                }
            }
        }
        return horarios;
    }

    /**
     * Guarda un nuevo estilista en la base de datos realizando una transacción:
     * 1. Inserta el registro en la tabla `usuario` y obtiene su ID.
     * 2. Inserta el registro en la tabla `empleado` utilizando el ID de usuario.
     *
     * @param estilista El objeto {@link Estilista} a guardar.
     * @return El objeto {@link Estilista} con los IDs generados (`idUsuario` e `idEmpleado`).
     * @throws SQLException Si ocurre un error en la transacción o el acceso a la BD.
     */
    public Estilista save(Estilista estilista) throws SQLException {
        String sqlUsuario = "INSERT INTO usuario (nombre, email, telefono, password, id_rol) VALUES (?, ?, ?, ?, ?)";
        String sqlEmpleado = "INSERT INTO empleado (id_usuario, nombre, telefono, imagen_perfil, puesto) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBconfig.getDataSource().getConnection()) {
            try {
                conn.setAutoCommit(false);

                // 1. Insertar Usuario
                try (PreparedStatement stmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                    stmtUsuario.setString(1, estilista.getNombre());
                    stmtUsuario.setString(2, estilista.getEmail());
                    stmtUsuario.setString(3, estilista.getTelefono());
                    stmtUsuario.setString(4, estilista.getPassword());
                    stmtUsuario.setInt(5, 2); // Rol Estilista = 2
                    stmtUsuario.executeUpdate();
                    try (ResultSet rs = stmtUsuario.getGeneratedKeys()) {
                        if (rs.next()) estilista.setIdUsuario(rs.getInt(1));
                        else throw new SQLException("No se generó id_usuario");
                    }
                }

                // 2. Insertar Empleado
                try (PreparedStatement stmtEmpleado = conn.prepareStatement(sqlEmpleado, Statement.RETURN_GENERATED_KEYS)) {
                    stmtEmpleado.setInt(1, estilista.getIdUsuario());
                    stmtEmpleado.setString(2, estilista.getNombre());
                    stmtEmpleado.setString(3, estilista.getTelefono());
                    stmtEmpleado.setString(4, estilista.getImagenPerfil());
                    stmtEmpleado.setString(5, estilista.getPuesto());
                    stmtEmpleado.executeUpdate();
                    try (ResultSet rs = stmtEmpleado.getGeneratedKeys()) {
                        if (rs.next()) estilista.setIdEmpleado(rs.getInt(1));
                    }
                }

                conn.commit();
                return estilista;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    /**
     * Actualiza los datos propios de la tabla empleado para el estilista.
     *
     * @param estilista El objeto {@link Estilista} con los datos actualizados y su ID de empleado.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Estilista estilista) throws SQLException {
        String sql = "UPDATE empleado SET nombre = ?, telefono = ?, imagen_perfil = ?, puesto = ? WHERE id_empleado = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, estilista.getNombre());
            stmt.setString(2, estilista.getTelefono());
            stmt.setString(3, estilista.getImagenPerfil());
            stmt.setString(4, estilista.getPuesto());
            stmt.setInt(5, estilista.getIdEmpleado());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Verifica si un estilista tiene citas pendientes o confirmadas.
     *
     * @param idEstilista El ID del estilista a verificar.
     * @return {@code true} si tiene citas activas, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean hasCitas(int idEstilista) throws SQLException {
        String sql = "SELECT 1 FROM cita WHERE id_estilista = ? AND estado_cita IN ('PENDIENTE', 'CONFIRMADA') LIMIT 1";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Elimina permanentemente el registro del estilista (empleado) de la base de datos.
     * Nota: Esto no borra el registro asociado en la tabla `usuario`.
     *
     * @param id El ID de empleado (id_empleado) a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM empleado WHERE id_empleado = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Busca una lista de estilistas que son aptos para realizar un servicio específico.
     *
     * @param idServicio El ID del servicio a buscar.
     * @return Una {@link List} de objetos {@link EstilistaDTO} activos que pueden realizar el servicio.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<EstilistaDTO> findEstilistasByServicio(int idServicio) throws SQLException {
        List<EstilistaDTO> estilistas = new ArrayList<>();
        String sql = "SELECT e.id_empleado, e.nombre, e.puesto AS especialidad, u.email, e.activo " +
                "FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "JOIN estilista_servicio es ON e.id_empleado = es.id_estilista " +
                "WHERE es.id_servicio = ? AND e.activo = TRUE AND u.id_rol = 2";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idServicio);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    EstilistaDTO dto = new EstilistaDTO();
                    dto.setIdEstilista(rs.getInt("id_empleado"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setEspecialidad(rs.getString("especialidad"));
                    dto.setEmail(rs.getString("email"));
                    dto.setActivo(rs.getBoolean("activo"));
                    estilistas.add(dto);
                }
            }
        }
        return estilistas;
    }

    /**
     * Asigna un servicio a un estilista en la tabla de relación `estilista_servicio`.
     *
     * @param idEstilista El ID del estilista.
     * @param idServicio El ID del servicio a asignar.
     * @return {@code true} si la asignación fue exitosa o si ya existía.
     * @throws SQLException Si ocurre un error de acceso a la base de datos (excepto duplicado).
     */
    public boolean asignarServicio(int idEstilista, int idServicio) throws SQLException {
        String sql = "INSERT INTO estilista_servicio (id_estilista, id_servicio) VALUES (?, ?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            stmt.setInt(2, idServicio);
            // Si ya existe la relación, la excepción de integridad (catch) lo manejará como éxito
            return stmt.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            return true; // Ya estaba asignado, se considera un éxito
        }
    }

    /**
     * Asigna un bloque de horario a un estilista.
     * 1. Verifica si la combinación de día/hora ya existe en la tabla `horario`.
     * 2. Si no existe, lo crea y obtiene el ID.
     * 3. Vincula el estilista con el `idHorario` en la tabla intermedia `estilista_horario`.
     *
     * @param idEstilista El ID del estilista.
     * @param dia El día de la semana (e.g., "Lunes").
     * @param inicio La hora de inicio del bloque (formato HH:MM:SS).
     * @param fin La hora de fin del bloque (formato HH:MM:SS).
     * @return {@code true} si la asignación fue exitosa o si ya existía.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean asignarHorario(int idEstilista, String dia, String inicio, String fin) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idHorario = 0;

        try {
            conn = DBconfig.getDataSource().getConnection();

            // 1. Verificar si el horario ya existe en la tabla 'horario'
            String sqlCheck = "SELECT id_horario FROM horario WHERE dia_semana = ? AND hora_inicio = ? AND hora_fin = ?";
            stmt = conn.prepareStatement(sqlCheck);
            stmt.setString(1, dia);
            stmt.setString(2, inicio);
            stmt.setString(3, fin);
            rs = stmt.executeQuery();

            if (rs.next()) {
                idHorario = rs.getInt("id_horario");
            } else {
                // 2. Si no existe, crearlo
                // Cerramos recursos previos
                rs.close();
                stmt.close();

                String sqlInsert = "INSERT INTO horario (dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?)";
                stmt = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, dia);
                stmt.setString(2, inicio);
                stmt.setString(3, fin);
                stmt.executeUpdate();

                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    idHorario = rs.getInt(1);
                }
            }

            // 3. Vincular en tabla intermedia 'estilista_horario'
            if (idHorario > 0) {
                // Cerramos resources previos
                stmt.close();

                String sqlLink = "INSERT INTO estilista_horario (id_estilista, id_horario) VALUES (?, ?)";
                stmt = conn.prepareStatement(sqlLink);
                stmt.setInt(1, idEstilista);
                stmt.setInt(2, idHorario);
                return stmt.executeUpdate() > 0;
            }
            return false;

        } catch (SQLIntegrityConstraintViolationException e) {
            return true; // Ya estaba asignado, se considera un éxito
        }
        finally {
        }
    }

}