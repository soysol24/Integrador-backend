package org.pi.dto;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información esencial de una pregunta,
 * incluyendo su estado de actividad y una respuesta asociada.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaDTO {

    /** Identificador único de la pregunta. */
    private int idPregunta;

    /** El texto completo de la pregunta. */
    private String pregunta;

    /** La respuesta proporcionada o el tipo de respuesta esperada. */
    private String respuesta;

    /** Categoría a la que pertenece la pregunta (si aplica). */
    private String categoria;

    /** Indica si la pregunta está activa en el sistema. */
    private boolean activo;

    // Getters y Setters

    /** Obtiene el ID de la pregunta. */
    public int getIdPregunta() { return idPregunta; }

    /** Establece el ID de la pregunta. */
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }

    /** Obtiene el texto de la pregunta. */
    public String getPregunta() { return pregunta; }

    /** Establece el texto de la pregunta. */
    public void setPregunta(String pregunta) { this.pregunta = pregunta; }

    /** Obtiene la respuesta asociada. */
    public String getRespuesta() { return respuesta; }

    /** Establece la respuesta asociada. */
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }

    /** Obtiene la categoría de la pregunta. */
    public String getCategoria() { return categoria; }

    /** Establece la categoría de la pregunta. */
    public void setCategoria(String categoria) { this.categoria = categoria; }

    /** Indica si la pregunta está activa. */
    public boolean isActivo() { return activo; }

    /** Establece el estado de actividad. */
    public void setActivo(boolean activo) { this.activo = activo; }
}