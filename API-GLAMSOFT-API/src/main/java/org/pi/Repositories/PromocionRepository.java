package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Promocion;
import org.pi.Models.Servicio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD y consultas
 * de la entidad {@link Promocion} en la base de datos.
 * Incluye métodos para manejar la relación de una promoción con múltiples {@link Servicio}s.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PromocionRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Promocion}.
     *
     * @param rs El resultado de la consulta SQL.
     * @return Un objeto {@link Promocion} completamente poblado.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Promocion mapResultSetToPromocion(ResultSet rs) throws SQLException {
        Promocion promo = new Promocion();
        promo.setIdPromocion(rs.getInt("id_promocion"));
        promo.setNombrePromocion(rs.getString("nombre_promocion"));
        promo.setTipoDescuento(rs.getString("tipo_descuento"));
        promo.setDescuento(rs.getDouble("valor_descuento"));
        promo.setFechaInicio(rs.getDate("fecha_inicio").toLocalDate());
        promo.setFechaFin(rs.getDate("fecha_fin").toLocalDate());
        return promo;
    }

    /**
     * Recupera todas las promociones registradas en la base de datos.
     *
     * @return Una {@link List} de objetos {@link Promocion}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Promocion> findAll() throws SQLException {
        List<Promocion> promociones = new ArrayList<>();
        String sql = "SELECT * FROM promocion";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                promociones.add(mapResultSetToPromocion(rs));
            }
        }
        return promociones;
    }

    /**
     * Busca una promoción por su identificador único.
     *
     * @param id El ID de la promoción a buscar.
     * @return El objeto {@link Promocion} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Promocion findById(int id) throws SQLException {
        String sql = "SELECT * FROM promocion WHERE id_promocion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPromocion(rs);
                }
            }
        }
        return null;
    }

    /**
     * Guarda una nueva promoción en la base de datos.
     * Asigna el ID generado al objeto {@link Promocion}.
     *
     * @param promo El objeto {@link Promocion} a guardar.
     * @return El objeto {@link Promocion} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Promocion save(Promocion promo) throws SQLException {
        String sql = "INSERT INTO promocion (nombre_promocion, tipo_descuento, valor_descuento, fecha_inicio, fecha_fin) VALUES (?,?,?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, promo.getNombrePromocion());
            stmt.setString(2, promo.getTipoDescuento());
            stmt.setDouble(3, promo.getDescuento());
            stmt.setDate(4, Date.valueOf(promo.getFechaInicio()));
            stmt.setDate(5, Date.valueOf(promo.getFechaFin()));

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        promo.setIdPromocion(rs.getInt(1));
                        return promo;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la promoción.");
        }
    }

    /**
     * Actualiza el nombre, el valor del descuento y la fecha de fin de una promoción existente.
     *
     * @param promo El objeto {@link Promocion} con los datos actualizados, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(Promocion promo) throws SQLException {
        String sql = "UPDATE promocion SET nombre_promocion = ?, valor_descuento = ?, fecha_fin = ? WHERE id_promocion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, promo.getNombrePromocion());
            stmt.setDouble(2, promo.getDescuento());
            stmt.setDate(3, Date.valueOf(promo.getFechaFin()));
            stmt.setInt(4, promo.getIdPromocion());
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina permanentemente una promoción por su identificador.
     *
     * @param id El ID de la promoción a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM promocion WHERE id_promocion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Asocia un servicio a una promoción existente en la tabla intermedia `servicio_promocion`.
     *
     * @param idPromocion El ID de la promoción.
     * @param idServicio El ID del servicio a asociar.
     * @return {@code true} si la inserción fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean addServicioToPromocion(int idPromocion, int idServicio) throws SQLException {
        String sql = "INSERT INTO servicio_promocion (id_promocion, id_servicio) VALUES (?, ?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPromocion);
            stmt.setInt(2, idServicio);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Recupera todos los servicios asociados a una promoción específica.
     *
     * @param idPromocion El ID de la promoción.
     * @return Una {@link List} de objetos {@link Servicio} asociados a la promoción.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Servicio> findServiciosByPromocionId(int idPromocion) throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT s.* FROM servicio s JOIN servicio_promocion sp ON s.id_servicio = sp.id_servicio WHERE sp.id_promocion = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPromocion);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Servicio servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("id_servicio"));
                    servicio.setNombreServicio(rs.getString("nombre_servicio"));
                    servicio.setPrecio(rs.getDouble("precio"));
                    // Nota: Se podría expandir el mapeo de Servicio si se requieren más campos
                    servicios.add(servicio);
                }
            }
        }
        return servicios;
    }
}