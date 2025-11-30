package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Rol;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * de la entidad {@link Rol} en la base de datos.
 * Maneja la persistencia de los roles de usuario que definen los permisos y el acceso al sistema.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RolRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Rol}.
     *
     * @param rs El resultado de la consulta SQL que contiene los datos del rol.
     * @return Un objeto Rol completamente poblado con los datos de la fila actual.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Rol mapResultSetToRol(ResultSet rs) throws SQLException {
        Rol rol = new Rol();
        rol.setIdRol(rs.getInt("id_rol"));
        rol.setNombreRol(rs.getString("nombre_rol"));
        rol.setDescripcion(rs.getString("descripcion"));
        rol.setActivo(rs.getBoolean("activo"));
        return rol;
    }

    /**
     * Recupera todos los roles activos de la base de datos.
     *
     * @return Una {@link List} de objetos {@link Rol} activos.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Rol> findAll() throws SQLException {
        List<Rol> roles = new ArrayList<>();
        String sql = "SELECT * FROM rol WHERE activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                roles.add(mapResultSetToRol(rs));
            }
        }
        return roles;
    }

    /**
     * Busca un rol por su identificador único.
     *
     * @param id El ID del rol a buscar.
     * @return El objeto {@link Rol} si se encuentra y está activo, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Rol findById(int id) throws SQLException {
        String sql = "SELECT * FROM rol WHERE id_rol = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRol(rs);
                }
            }
        }
        return null;
    }

    /**
     * Guarda un nuevo rol en la base de datos.
     * Asigna el ID generado al objeto {@link Rol}.
     *
     * @param rol El objeto {@link Rol} a guardar.
     * @return El objeto {@link Rol} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Rol save(Rol rol) throws SQLException {
        String sql = "INSERT INTO rol(nombre_rol, descripcion, activo) VALUES(?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, rol.getNombreRol());
            stmt.setString(2, rol.getDescripcion());
            stmt.setBoolean(3, rol.isActivo());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        rol.setIdRol(rs.getInt(1));
                        return rol;
                    }
                }
            }
            throw new SQLException("No se pudo guardar el rol.");
        }
    }

    /**
     * Actualiza el nombre y la descripción de un rol existente.
     *
     * @param rol El objeto {@link Rol} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Rol rol) throws SQLException {
        String sql = "UPDATE rol SET nombre_rol = ?, descripcion = ? WHERE id_rol = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, rol.getNombreRol());
            stmt.setString(2, rol.getDescripcion());
            stmt.setInt(3, rol.getIdRol());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de un rol, marcándolo como inactivo.
     *
     * @param id El ID del rol a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE rol SET activo = FALSE WHERE id_rol = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}