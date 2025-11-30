package org.pi.dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) utilizado para gestionar y transferir la información completa
 * de una pregunta asociada a un formulario o servicio.
 * Esta estructura está diseñada para trabajar con la lógica de negocio, incluyendo
 * la representación de las opciones de respuesta como una {@link List}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaFormularioDTO {

    /** Identificador único de la pregunta. */
    private Integer idPregunta;

    /** Identificador del servicio al que está vinculada la pregunta (si aplica). */
    private Integer idServicio;

    /** El texto completo de la pregunta. */
    private String pregunta;

    /** El tipo de entrada de datos esperado (e.g., "texto", "opcion_multiple", "si_no", "numero"). */
    private String tipoRespuesta;

    /** Lista de las posibles opciones de respuesta (utilizada para tipos como 'opcion_multiple'). */
    private List<String> opciones;

    /** Indica si la respuesta a esta pregunta es obligatoria. */
    private Boolean obligatoria;

    /** El orden en el que debe mostrarse la pregunta dentro del formulario. */
    private Integer orden;

    /** Indica si la pregunta está activa y visible. */
    private Boolean activo;

    // Getters y Setters

    /** Obtiene el ID de la pregunta. */
    public Integer getIdPregunta() {
        return idPregunta;
    }

    /** Establece el ID de la pregunta. */
    public void setIdPregunta(Integer idPregunta) {
        this.idPregunta = idPregunta;
    }

    /** Obtiene el ID del servicio asociado. */
    public Integer getIdServicio() {
        return idServicio;
    }

    /** Establece el ID del servicio asociado. */
    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    /** Obtiene el texto de la pregunta. */
    public String getPregunta() {
        return pregunta;
    }

    /** Establece el texto de la pregunta. */
    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    /** Obtiene el tipo de respuesta esperado. */
    public String getTipoRespuesta() {
        return tipoRespuesta;
    }

    /** Establece el tipo de respuesta esperado. */
    public void setTipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    /** Obtiene la lista de opciones de respuesta. */
    public List<String> getOpciones() {
        return opciones;
    }

    /** Establece la lista de opciones de respuesta. */
    public void setOpciones(List<String> opciones) {
        this.opciones = opciones;
    }

    /** Indica si la pregunta es obligatoria. */
    public Boolean getObligatoria() {
        return obligatoria;
    }

    /** Establece si la pregunta es obligatoria. */
    public void setObligatoria(Boolean obligatoria) {
        this.obligatoria = obligatoria;
    }

    /** Obtiene el orden de la pregunta. */
    public Integer getOrden() {
        return orden;
    }

    /** Establece el orden de la pregunta. */
    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    /** Indica si la pregunta está activa. */
    public Boolean getActivo() {
        return activo;
    }

    /** Establece si la pregunta está activa. */
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}