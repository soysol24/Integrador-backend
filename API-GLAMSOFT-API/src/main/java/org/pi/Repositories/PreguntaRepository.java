package org.pi.Repositories;

import com.google.gson.Gson;
import org.pi.Config.DBconfig;
import org.pi.Models.Pregunta;
import org.pi.dto.PreguntaFormularioDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * de la entidad {@link Pregunta} en la base de datos.
 * Esta clase maneja la persistencia de las preguntas asociadas a servicios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaRepository {

    /**
     * Mapea un {@link ResultSet} de una consulta SQL a un objeto {@link Pregunta}.
     *
     * @param rs El resultado de la consulta SQL que contiene los datos de la pregunta.
     * @return Un objeto Pregunta completamente poblado con los datos de la fila actual.
     * @throws SQLException Si ocurre un error al acceder a los datos del ResultSet.
     */
    private Pregunta mapResultSetToPregunta(ResultSet rs) throws SQLException {
        Pregunta pregunta = new Pregunta();
        pregunta.setIdPregunta(rs.getInt("id_pregunta"));
        pregunta.setPregunta(rs.getString("texto_pregunta"));
        pregunta.setTipoRespuesta(rs.getString("tipo_respuesta"));
        pregunta.setOpciones(rs.getString("opciones")); // Opciones se almacena como String JSON
        pregunta.setObligatoria(rs.getBoolean("obligatoria"));
        pregunta.setOrden(rs.getInt("orden"));
        pregunta.setActivo(rs.getBoolean("activo"));
        pregunta.setIdServicio(rs.getInt("id_servicio"));
        return pregunta;
    }

    /**
     * Recupera todas las preguntas activas asociadas a un servicio específico, ordenadas por el campo 'orden'.
     *
     * @param idServicio El ID del servicio cuyas preguntas se desean buscar.
     * @return Una {@link List} de objetos {@link Pregunta} activos.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<Pregunta> findByServicioId(int idServicio) throws SQLException {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = "SELECT * FROM pregunta WHERE id_servicio = ? AND activo = TRUE ORDER BY orden";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idServicio);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    preguntas.add(mapResultSetToPregunta(rs));
                }
            }
        }
        return preguntas;
    }

    /**
     * Busca una pregunta por su identificador único.
     *
     * @param id El ID de la pregunta a buscar.
     * @return El objeto {@link Pregunta} si se encuentra, o {@code null} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public Pregunta findById(int id) throws SQLException {
        String sql = "SELECT * FROM pregunta WHERE id_pregunta = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPregunta(rs);
                }
            }
        }
        return null;
    }

    /**
     * Guarda una nueva pregunta en la base de datos.
     * Los datos de las opciones se serializan a una cadena JSON antes de la inserción.
     *
     * @param dto El objeto {@link PreguntaFormularioDTO} que contiene los datos de la pregunta.
     * @return Un objeto {@link Pregunta} con el ID generado por la BD.
     * @throws SQLException Si ocurre un error al insertar o no se obtiene el ID generado.
     */
    public Pregunta save(PreguntaFormularioDTO dto) throws SQLException {
        String sql = "INSERT INTO pregunta(id_servicio, texto_pregunta, tipo_respuesta, opciones, obligatoria, orden, activo) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, dto.getIdServicio());
            stmt.setString(2, dto.getPregunta());
            stmt.setString(3, dto.getTipoRespuesta());
            // Serialización a JSON
            stmt.setString(4, new Gson().toJson(dto.getOpciones()));
            stmt.setBoolean(5, dto.getObligatoria());
            stmt.setInt(6, dto.getOrden());
            stmt.setBoolean(7, dto.getActivo());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        Pregunta p = new Pregunta();
                        p.setIdPregunta(rs.getInt(1));
                        return p;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la pregunta.");
        }
    }

    /**
     * Actualiza los datos de una pregunta existente.
     * Los datos de las opciones se serializan a una cadena JSON antes de la actualización.
     *
     * @param id El ID de la pregunta a actualizar.
     * @param dto El objeto {@link PreguntaFormularioDTO} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean update(int id, PreguntaFormularioDTO dto) throws SQLException {
        String sql = "UPDATE pregunta SET id_servicio = ?, texto_pregunta = ?, tipo_respuesta = ?, opciones = ?, obligatoria = ?, orden = ?, activo = ? WHERE id_pregunta = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, dto.getIdServicio());
            stmt.setString(2, dto.getPregunta());
            stmt.setString(3, dto.getTipoRespuesta());
            // Serialización a JSON
            stmt.setString(4, new Gson().toJson(dto.getOpciones()));
            stmt.setBoolean(5, dto.getObligatoria());
            stmt.setInt(6, dto.getOrden());
            stmt.setBoolean(7, dto.getActivo());
            stmt.setInt(8, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Realiza un "borrado suave" (soft delete) de una pregunta, marcándola como inactiva.
     *
     * @param id El ID de la pregunta a desactivar.
     * @return {@code true} si la operación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE pregunta SET activo = FALSE WHERE id_pregunta = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}