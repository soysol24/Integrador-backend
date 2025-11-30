package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Portafolio;
import org.pi.dto.PortafolioDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD
 * de la entidad {@link Portafolio} en la base de datos.
 * Maneja la persistencia de las imágenes o entradas del portafolio de los estilistas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PortafolioRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link PortafolioDTO}.
     * Este método incluye campos adicionales si están presentes en la consulta (e.g., nombre de la categoría, visitas).
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link PortafolioDTO} poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private PortafolioDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        PortafolioDTO dto = new PortafolioDTO();
        dto.setIdImagen(rs.getInt("id_imagen"));
        dto.setTitulo(rs.getString("titulo"));
        dto.setDescripcion(rs.getString("descripcion"));
        dto.setUrlImagen(rs.getString("url"));
        dto.setFecha(rs.getTimestamp("fecha_creacion").toLocalDateTime());
        dto.setDestacado(rs.getBoolean("destacado"));

        if (hasColumn(rs, "nombre_categoria")) {
            dto.setCategoria(rs.getString("nombre_categoria"));
        }
        if (hasColumn(rs, "visitas")) {
            dto.setVisitas(rs.getInt("visitas"));
        }
        return dto;
    }

    /**
     * Recupera todas las entradas de portafolio, incluyendo el nombre de la categoría asociada,
     * ordenadas por fecha de creación descendente.
     *
     * @return Una {@link List} de objetos {@link PortafolioDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<PortafolioDTO> findAll() throws SQLException {
        List<PortafolioDTO> portafolios = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre_categoria FROM portafolio p " +
                "LEFT JOIN categoria c ON p.id_categoria = c.id_categoria " +
                "ORDER BY p.fecha_creacion DESC";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                portafolios.add(mapResultSetToDTO(rs));
            }
        }
        return portafolios;
    }

    /**
     * Busca una entrada de portafolio específica por su identificador único.
     *
     * @param id El ID de la imagen del portafolio a buscar.
     * @return El objeto {@link PortafolioDTO} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public PortafolioDTO findById(int id) throws SQLException {
        String sql = "SELECT p.*, c.nombre_categoria FROM portafolio p " +
                "LEFT JOIN categoria c ON p.id_categoria = c.id_categoria " +
                "WHERE p.id_imagen = ?";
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
     * Guarda una nueva entrada de portafolio en la base de datos.
     * Asigna el ID generado al objeto {@link Portafolio}.
     *
     * @param portafolio El objeto {@link Portafolio} a guardar.
     * @return El objeto {@link Portafolio} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Portafolio save(Portafolio portafolio) throws SQLException {
        String sql = "INSERT INTO portafolio(titulo, descripcion, url, id_categoria, destacado) VALUES(?,?,?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, portafolio.getTitulo());
            stmt.setString(2, portafolio.getDescripcion());
            stmt.setString(3, portafolio.getUrl());
            stmt.setObject(4, portafolio.getIdCategoria()); // setObject para manejar nulos
            stmt.setBoolean(5, portafolio.isDestacado());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        portafolio.setIdImagen(rs.getInt(1));
                        return portafolio;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la entrada del portafolio.");
        }
    }

    /**
     * Actualiza los campos de una entrada de portafolio existente.
     *
     * @param portafolio El objeto {@link Portafolio} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Portafolio portafolio) throws SQLException {
        String sql = "UPDATE portafolio SET titulo = ?, descripcion = ?, url = ?, id_categoria = ?, destacado = ? WHERE id_imagen = ?";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, portafolio.getTitulo());
            stmt.setString(2, portafolio.getDescripcion());
            stmt.setString(3, portafolio.getUrl());
            stmt.setObject(4, portafolio.getIdCategoria());
            stmt.setBoolean(5, portafolio.isDestacado());
            stmt.setInt(6, portafolio.getIdImagen());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina permanentemente una entrada de portafolio por su identificador.
     *
     * @param id El ID de la imagen (id_imagen) a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM portafolio WHERE id_imagen = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Método auxiliar para verificar si una columna existe en el {@link ResultSet}.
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