package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Categoria;
import org.pi.Models.Servicio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona el acceso y las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * relacionadas con la entidad {@link Categoria} en la base de datos.
 * Utiliza JDBC y la configuración de conexión proporcionada por {@link DBconfig}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CategoriaRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Categoria}.
     *
     * @param rs El resultado de la consulta SQL que contiene los datos de la categoría.
     * @return Un objeto Categoria completamente poblado con los datos de la fila actual.
     * @throws SQLException Si ocurre un error al acceder a la base de datos.
     */
    private Categoria mapResultSetToCategoria(ResultSet rs) throws SQLException {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(rs.getInt("id_categoria"));
        categoria.setNombreCategoria(rs.getString("nombre_categoria"));
        categoria.setDescripcion(rs.getString("descripcion"));
        categoria.setActivo(rs.getBoolean("activo"));
        return categoria;
    }

    /**
     * Recupera todas las categorías activas de la base de datos.
     *
     * @return Una {@link List} de objetos {@link Categoria} activos.
     * @throws SQLException Si ocurre un error en la conexión o la consulta a la BD.
     */
    public List<Categoria> findAll() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM categoria WHERE activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                categorias.add(mapResultSetToCategoria(rs));
            }
        }
        return categorias;
    }

    /**
     * Busca una categoría por su identificador único.
     *
     * @param id El ID de la categoría a buscar.
     * @return El objeto {@link Categoria} si se encuentra y está activo, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error en la conexión o la consulta a la BD.
     */
    public Categoria findById(int id) throws SQLException {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCategoria(rs);
                }
            }
        }
        return null;
    }

    /**
     * Recupera una lista de servicios que pertenecen a una categoría específica.
     *
     * @param idCategoria El ID de la categoría cuyos servicios se desean buscar.
     * @return Una {@link List} de objetos {@link Servicio} activos asociados a la categoría.
     * @throws SQLException Si ocurre un error en la conexión o la consulta a la BD.
     */
    public List<Servicio> findServiciosByCategoriaId(int idCategoria) throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT id_servicio, nombre_servicio, precio FROM servicio WHERE id_categoria = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCategoria);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Servicio servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("id_servicio"));
                    servicio.setNombreServicio(rs.getString("nombre_servicio"));
                    servicio.setPrecio(rs.getDouble("precio"));
                    servicios.add(servicio);
                }
            }
        }
        return servicios;
    }

    /**
     * Guarda una nueva categoría en la base de datos.
     * Después de la inserción, actualiza el objeto {@link Categoria} con el ID generado.
     *
     * @param categoria El objeto {@link Categoria} a guardar.
     * @return El objeto {@link Categoria} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error en la base de datos o no se pudo generar la clave.
     */
    public Categoria save(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO categoria(nombre_categoria, descripcion, activo) VALUES(?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setBoolean(3, categoria.isActivo());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        categoria.setIdCategoria(rs.getInt(1));
                        return categoria;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la categoría.");
        }
    }

    /**
     * Actualiza los datos de una categoría existente en la base de datos.
     *
     * @param categoria El objeto {@link Categoria} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa (una fila afectada), {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la conexión o la consulta a la BD.
     */
    public boolean update(Categoria categoria) throws SQLException {
        String sql = "UPDATE categoria SET nombre_categoria = ?, descripcion = ? WHERE id_categoria = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setInt(3, categoria.getIdCategoria());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de una categoría, marcándola como inactiva.
     *
     * @param id El ID de la categoría a desactivar.
     * @return {@code true} si la operación fue exitosa (una fila afectada), {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la conexión o la consulta a la BD.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE categoria SET activo = FALSE WHERE id_categoria = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}