package org.pi.Models;

/**
 * Representa una pregunta dentro de una encuesta o formulario del sistema.
 * Define el tipo de respuesta esperada, si es obligatoria y las posibles opciones
 * si se trata de una pregunta de selección múltiple o única.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Pregunta {

    /** Identificador único de la pregunta. */
    private int idPregunta;

    /** El texto completo de la pregunta. */
    private String pregunta;

    /** El tipo de entrada de datos esperado (e.g., "TEXTO", "NUMERO", "SELECCION_UNICA"). */
    private String tipoRespuesta;

    /** Las opciones de respuesta para preguntas de selección, almacenadas como una cadena de formato JSON. */
    private String opciones; // Se almacenará como JSON String

    /** Indica si el usuario debe responder obligatoriamente a esta pregunta. */
    private boolean obligatoria;

    /** El orden en el que debe mostrarse la pregunta dentro del formulario. */
    private int orden;

    /** Indica si la pregunta está actualmente activa y visible en el sistema. */
    private boolean activo;

    /** Identificador opcional del servicio al que está vinculada esta pregunta (puede ser nulo). */
    private Integer idServicio;

    // Nota: No se proporcionaron constructores adicionales con parámetros.

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Pregunta con valores predeterminados.
     */
    public Pregunta() {
    }

    // Constructores, getters y setters

    /**
     * Obtiene el identificador único de la pregunta.
     *
     * @return El ID de la pregunta.
     */
    public int getIdPregunta() {
        return idPregunta;
    }

    /**
     * Establece el identificador único de la pregunta.
     *
     * @param idPregunta El nuevo ID de la pregunta.
     */
    public void setIdPregunta(int idPregunta) {
        this.idPregunta = idPregunta;
    }

    /**
     * Obtiene el texto completo de la pregunta.
     *
     * @return El texto de la pregunta.
     */
    public String getPregunta() {
        return pregunta;
    }

    /**
     * Establece el texto completo de la pregunta.
     *
     * @param pregunta El nuevo texto de la pregunta.
     */
    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    /**
     * Obtiene el tipo de respuesta esperado para esta pregunta.
     *
     * @return El tipo de respuesta (e.g., "TEXTO").
     */
    public String getTipoRespuesta() {
        return tipoRespuesta;
    }

    /**
     * Establece el tipo de respuesta esperado para esta pregunta.
     *
     * @param tipoRespuesta El nuevo tipo de respuesta.
     */
    public void setTipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    /**
     * Obtiene las opciones de respuesta como una cadena JSON.
     *
     * @return La cadena JSON que contiene las opciones, o {@code null} si no aplica.
     */
    public String getOpciones() {
        return opciones;
    }

    /**
     * Establece las opciones de respuesta como una cadena JSON.
     *
     * @param opciones La nueva cadena JSON de opciones.
     */
    public void setOpciones(String opciones) {
        this.opciones = opciones;
    }

    /**
     * Indica si la respuesta a esta pregunta es obligatoria.
     *
     * @return {@code true} si es obligatoria, {@code false} en caso contrario.
     */
    public boolean isObligatoria() {
        return obligatoria;
    }

    /**
     * Establece si la respuesta a esta pregunta es obligatoria.
     *
     * @param obligatoria El nuevo estado de obligatoriedad.
     */
    public void setObligatoria(boolean obligatoria) {
        this.obligatoria = obligatoria;
    }

    /**
     * Obtiene el orden de visualización de la pregunta.
     *
     * @return El número de orden.
     */
    public int getOrden() {
        return orden;
    }

    /**
     * Establece el orden de visualización de la pregunta.
     *
     * @param orden El nuevo número de orden.
     */
    public void setOrden(int orden) {
        this.orden = orden;
    }

    /**
     * Indica si la pregunta está activa y visible.
     *
     * @return {@code true} si está activa, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad de la pregunta.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * Obtiene el identificador opcional del servicio al que está vinculada la pregunta.
     *
     * @return El ID del servicio, o {@code null}.
     */
    public Integer getIdServicio() {
        return idServicio;
    }

    /**
     * Establece el identificador opcional del servicio al que está vinculada la pregunta.
     *
     * @param idServicio El nuevo ID del servicio.
     */
    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }
}