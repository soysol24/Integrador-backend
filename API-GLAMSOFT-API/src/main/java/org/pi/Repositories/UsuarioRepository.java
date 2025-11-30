package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad base {@link Usuario} en la base de datos.
 * Esta clase maneja la autenticación y la información fundamental de todos los usuarios del sistema.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class UsuarioRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Usuario}.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link Usuario} completamente poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getString("telefono"),
                rs.getString("password"),
                rs.getInt("id_rol"),
                rs.getBoolean("activo")
        );
    }

    /**
     * Busca los IDs de usuario de todos los administradores (id_rol = 1) y el ID de un estilista específico.
     * Utiliza una cláusula UNION para obtener ambos conjuntos de IDs en una sola consulta.
     *
     * @param idEstilista El ID del empleado/estilista cuyo ID de usuario se desea incluir.
     * @return Una {@link List} de {@link Integer} con los IDs de usuario encontrados.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Integer> findAdminAndEstilistaIds(int idEstilista) throws SQLException {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_usuario FROM usuario WHERE id_rol = 1 " + // Admins
                "UNION " +
                "SELECT id_usuario FROM empleado WHERE id_empleado = ?"; // Estilista (se busca el id_usuario a través de id_empleado)
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getInt("id_usuario"));
                }
            }
        }
        return ids;
    }

    /**
     * Busca un usuario por su identificador único.
     *
     * @param id El ID del usuario a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Usuario findUserById(int id) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    /**
     * Busca un usuario por su correo electrónico (utilizado para autenticación/login).
     *
     * @param email El correo electrónico a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Usuario findUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    /**
     * Busca un usuario por su número de teléfono.
     *
     * @param telefono El número de teléfono a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Usuario findUserByTelefono(String telefono) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE telefono = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, telefono);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    /**
     * Guarda un nuevo usuario en la base de datos dentro de una transacción.
     * Asigna el ID generado al objeto {@link Usuario}.
     *
     * @param usuario El objeto {@link Usuario} a guardar.
     * @return El objeto {@link Usuario} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error en la transacción o el acceso a la BD.
     */
    public Usuario saveUser(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario(nombre, email, telefono, password, id_rol) VALUES(?,?,?,?,?)";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet claves = null;

        try {
            conn = DBconfig.getDataSource().getConnection();
            conn.setAutoCommit(false);

            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getPassword());
            stmt.setInt(5, usuario.getIdRol());

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el registro de usuario.");
            }

            claves = stmt.getGeneratedKeys();
            if (claves.next()) {
                usuario.setIdUsuario(claves.getInt(1));
            } else {
                throw new SQLException("No se encontró el ID generado para el usuario.");
            }

            conn.commit();
            return usuario;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (claves != null) try { claves.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (stmt != null) try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * Actualiza los campos principales de un usuario existente, incluyendo la contraseña y el rol.
     *
     * @param usuario El objeto {@link Usuario} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean updateUser(Usuario usuario) throws SQLException {
        String sql = "UPDATE usuario SET nombre = ?, email = ?, telefono = ?, password = ?, id_rol = ? WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getPassword());
            stmt.setInt(5, usuario.getIdRol());
            stmt.setInt(6, usuario.getIdUsuario());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de un usuario, marcándolo como inactivo.
     *
     * @param id El ID del usuario a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDeleteUser(int id) throws SQLException {
        String sql = "UPDATE usuario SET activo = FALSE WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}