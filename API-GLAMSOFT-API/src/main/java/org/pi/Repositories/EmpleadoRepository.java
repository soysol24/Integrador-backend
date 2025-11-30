package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD
 * de la entidad {@link Empleado} en la base de datos.
 * Maneja la integración de los datos del empleado con la tabla base {@link org.pi.Models.Usuario}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EmpleadoRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Empleado}.
     * Este método intenta mapear campos que pueden venir de un JOIN (como email y id_rol)
     * o de la tabla principal.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link Empleado} completamente poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Empleado mapResultSetToEmpleado(ResultSet rs) throws SQLException {
        Empleado emp = new Empleado();
        emp.setIdEmpleado(rs.getInt("id_empleado"));
        emp.setIdUsuario(rs.getInt("id_usuario"));
        emp.setPuesto(rs.getString("puesto"));
        emp.setImagenPerfil(rs.getString("imagen_perfil"));

        // Mapeamos datos redundantes de la tabla empleado (si existen)
        try { emp.setNombre(rs.getString("nombre")); } catch (SQLException e) {}
        try { emp.setTelefono(rs.getString("telefono")); } catch (SQLException e) {}

        // Intentamos obtener email y rol del JOIN con usuario si existen
        try { emp.setEmail(rs.getString("email")); } catch (SQLException e) {}
        try { emp.setIdRol(rs.getInt("id_rol")); } catch (SQLException e) {}

        return emp;
    }

    /**
     * Recupera todos los empleados del sistema, incluyendo sus datos básicos de usuario (email, rol).
     *
     * @return Una {@link List} de objetos {@link Empleado}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Empleado> findAll() throws SQLException {
        String sql = "SELECT e.*, u.email, u.id_rol " +
                "FROM empleado e " +
                "LEFT JOIN usuario u ON e.id_usuario = u.id_usuario";
        List<Empleado> empleados = new ArrayList<>();
        try (Connection conn = DBconfig.getDataSource().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                empleados.add(mapResultSetToEmpleado(rs));
            }
        }
        return empleados;
    }

    /**
     * Busca un empleado por su identificador único de empleado (id_empleado).
     *
     * @param id El ID del empleado a buscar.
     * @return El objeto {@link Empleado} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Empleado findById(int id) throws SQLException {
        String sql = "SELECT e.*, u.email, u.id_rol FROM empleado e " +
                "LEFT JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "WHERE e.id_empleado = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEmpleado(rs);
                }
            }
        }
        return null;
    }

    /**
     * Busca una lista de empleados asociados a un rol específico.
     *
     * @param idRol El ID del rol de usuario a buscar.
     * @return Una {@link List} de objetos {@link Empleado} con el rol especificado.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Empleado> findByRol(int idRol) throws SQLException {
        String sql = "SELECT e.*, u.email, u.id_rol FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "WHERE u.id_rol = ?";
        List<Empleado> empleados = new ArrayList<>();
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idRol);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    empleados.add(mapResultSetToEmpleado(rs));
                }
            }
        }
        return empleados;
    }

    /**
     * Guarda un nuevo registro de empleado en la base de datos.
     * Se espera que el ID de usuario (id_usuario) ya haya sido generado previamente.
     *
     * @param empleado El objeto {@link Empleado} a guardar, debe contener un id_usuario válido.
     * @return El objeto {@link Empleado} con el ID de empleado (id_empleado) generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Empleado save(Empleado empleado) throws SQLException {
        String sql = "INSERT INTO empleado (id_usuario, puesto, imagen_perfil, nombre, telefono) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, empleado.getIdUsuario());
            stmt.setString(2, empleado.getPuesto());
            stmt.setString(3, empleado.getImagenPerfil());
            // Datos redundantes requeridos por la tabla empleado
            stmt.setString(4, empleado.getNombre());
            stmt.setString(5, empleado.getTelefono());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("No se pudo crear el registro de empleado.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    empleado.setIdEmpleado(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo ID para el empleado.");
                }
            }
        }
        return empleado;
    }

    /**
     * Actualiza los datos propios de la tabla empleado (puesto, imagen_perfil, nombre, telefono).
     * Nota: Los datos de la tabla usuario (email, password, etc.) deben ser actualizados por el UsuarioRepository.
     *
     * @param empleado El objeto {@link Empleado} con los nuevos valores y el ID de usuario.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Empleado empleado) throws SQLException {
        // Actualizamos solo los datos propios de la tabla empleado
        String sql = "UPDATE empleado SET puesto = ?, imagen_perfil = ?, nombre = ?, telefono = ? WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, empleado.getPuesto());
            stmt.setString(2, empleado.getImagenPerfil());
            stmt.setString(3, empleado.getNombre());
            stmt.setString(4, empleado.getTelefono());
            stmt.setInt(5, empleado.getIdUsuario());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina permanentemente un registro de empleado por su ID de empleado.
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
}