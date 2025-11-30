package org.pi.dto;

/**
 * Data Transfer Object (DTO) utilizado para encapsular la respuesta de un cliente
 * a una pregunta específica dentro de un formulario de cita.
 * Esta estructura es fundamental para serializar la información de las respuestas
 * y almacenarla como JSON en la base de datos (visto en {@link org.pi.Repositories.CitaRepository}).
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RespuestaFormularioDTO {

    /** Identificador de la pregunta a la que se está respondiendo. */
    private Integer idPregunta;

    /** El texto de la pregunta (incluido por contexto). */
    private String pregunta;

    /** La respuesta proporcionada por el usuario (puede ser texto o la opción seleccionada). */
    private String respuesta;

    // Getters y Setters

    /** Obtiene el ID de la pregunta. */
    public Integer getIdPregunta() {
        return idPregunta;
    }

    /** Establece el ID de la pregunta. */
    public void setIdPregunta(Integer idPregunta) {
        this.idPregunta = idPregunta;
    }

    /** Obtiene el texto de la pregunta. */
    public String getPregunta() {
        return pregunta;
    }

    /** Establece el texto de la pregunta. */
    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    /** Obtiene la respuesta del usuario. */
    public String getRespuesta() {
        return respuesta;
    }

    /** Establece la respuesta del usuario. */
    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
}