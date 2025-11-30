package org.pi.Services;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.pi.Models.Pregunta;
import org.pi.Repositories.PreguntaRepository;
import org.pi.dto.PreguntaFormularioDTO;

import java.lang.reflect.Type;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Pregunta}.
 * Esta capa es responsable de la conversión de datos, incluyendo la serialización/deserialización
 * de las opciones de respuesta (JSON) almacenadas en el modelo {@link Pregunta} al DTO.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaService {

    /** Repositorio utilizado para acceder a los datos de las preguntas. */
    private final PreguntaRepository preguntaRepository;
    /** Instancia de Gson para serializar y deserializar los campos de opciones. */
    private final Gson gson = new Gson();

    /**
     * Constructor que inyecta la dependencia del Repositorio de Preguntas.
     *
     * @param preguntaRepository Instancia del {@link PreguntaRepository} a utilizar.
     */
    public PreguntaService(PreguntaRepository preguntaRepository) {
        this.preguntaRepository = preguntaRepository;
    }

    /**
     * Convierte un objeto {@link Pregunta} (Modelo, con opciones en String JSON)
     * a un objeto {@link PreguntaFormularioDTO} (con opciones como List<String>).
     *
     * @param pregunta El objeto Modelo a convertir.
     * @return El DTO poblado con los datos de la pregunta.
     */
    private PreguntaFormularioDTO toDTO(Pregunta pregunta) {
        PreguntaFormularioDTO dto = new PreguntaFormularioDTO();
        dto.setIdPregunta(pregunta.getIdPregunta());
        dto.setIdServicio(pregunta.getIdServicio());
        dto.setPregunta(pregunta.getPregunta());
        dto.setTipoRespuesta(pregunta.getTipoRespuesta());

        // Deserialización de la cadena JSON de opciones a List<String>
        Type listType = new TypeToken<List<String>>() {}.getType();
        List<String> opciones = gson.fromJson(pregunta.getOpciones(), listType);
        dto.setOpciones(opciones);

        dto.setObligatoria(pregunta.isObligatoria());
        dto.setOrden(pregunta.getOrden());
        dto.setActivo(pregunta.isActivo());
        return dto;
    }

    /**
     * Recupera todas las preguntas activas asociadas a un servicio y las convierte a DTOs.
     *
     * @param idServicio El ID del servicio.
     * @return Una {@link List} de objetos {@link PreguntaFormularioDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<PreguntaFormularioDTO> getPreguntasByServicio(int idServicio) throws SQLException {
        return preguntaRepository.findByServicioId(idServicio).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Crea y guarda una nueva pregunta.
     * La serialización de las opciones (List<String> a JSON String) ocurre en el Repositorio.
     *
     * @param dto El objeto {@link PreguntaFormularioDTO} a guardar.
     * @return El objeto {@link Pregunta} creado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Pregunta create(PreguntaFormularioDTO dto) throws SQLException {
        return preguntaRepository.save(dto);
    }

    /**
     * Actualiza la información de una pregunta existente.
     *
     * @param id El ID de la pregunta a actualizar.
     * @param dto El objeto {@link PreguntaFormularioDTO} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, PreguntaFormularioDTO dto) throws SQLException {
        return preguntaRepository.update(id, dto);
    }

    /**
     * Desactiva (soft delete) una pregunta existente.
     *
     * @param id El ID de la pregunta a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return preguntaRepository.softDelete(id);
    }
}