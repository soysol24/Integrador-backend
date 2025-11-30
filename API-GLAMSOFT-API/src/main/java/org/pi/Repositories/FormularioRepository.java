package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Formulario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * de la entidad {@link Formulario} en la base de datos.
 * Esta clase maneja la persistencia de las plantillas de formularios de preguntas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class FormularioRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Formulario}.
     *
     * @param rs El resultado de la consulta SQL que contiene los datos del formulario.
     * @return Un objeto Formulario completamente poblado con los datos de la fila actual.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Formulario mapResultSetToFormulario(ResultSet rs) throws SQLException {
        Formulario formulario = new Formulario();
        formulario.setIdFormulario(rs.getInt("id_formulario"));
        formulario.setNombreFormulario(rs.getString("nombre_formulario"));
        formulario.setDescripcion(rs.getString("descripcion"));
        formulario.setActivo(rs.getBoolean("activo"));
        return formulario;
    }

    /**
     * Recupera todos los formularios activos de la base de datos.
     *
     * @return Una {@link List} de objetos {@link Formulario} activos.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Formulario> findAll() throws SQLException {
        List<Formulario> formularios = new ArrayList<>();
        String sql = "SELECT * FROM formulario WHERE activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                formularios.add(mapResultSetToFormulario(rs));
            }
        }
        return formularios;
    }

    /**
     * Busca un formulario por su identificador único.
     *
     * @param id El ID del formulario a buscar.
     * @return El objeto {@link Formulario} si se encuentra y está activo, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Formulario findById(int id) throws SQLException {
        String sql = "SELECT * FROM formulario WHERE id_formulario = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFormulario(rs);
                }
            }
        }
        return null;
    }

    /**
     * Guarda un nuevo formulario en la base de datos.
     * Asigna el ID generado al objeto {@link Formulario}.
     *
     * @param formulario El objeto {@link Formulario} a guardar.
     * @return El objeto {@link Formulario} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Formulario save(Formulario formulario) throws SQLException {
        String sql = "INSERT INTO formulario(nombre_formulario, descripcion) VALUES(?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, formulario.getNombreFormulario());
            stmt.setString(2, formulario.getDescripcion());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        formulario.setIdFormulario(rs.getInt(1));
                        return formulario;
                    }
                }
            }
            throw new SQLException("No se pudo guardar el formulario.");
        }
    }

    /**
     * Actualiza el nombre y la descripción de un formulario existente.
     *
     * @param formulario El objeto {@link Formulario} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Formulario formulario) throws SQLException {
        String sql = "UPDATE formulario SET nombre_formulario = ?, descripcion = ? WHERE id_formulario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, formulario.getNombreFormulario());
            stmt.setString(2, formulario.getDescripcion());
            stmt.setInt(3, formulario.getIdFormulario());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de un formulario, marcándolo como inactivo.
     *
     * @param id El ID del formulario a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE formulario SET activo = FALSE WHERE id_formulario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}