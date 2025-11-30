package org.pi.Models;

/**
 * Representa un formulario o plantilla de datos dentro del sistema,
 * que puede estar asociado a roles, permisos, o secciones de la aplicación.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Formulario {

    /** Identificador único del formulario. */
    private int idFormulario;

    /** Nombre descriptivo del formulario (e.g., "Formulario de Registro de Clientes"). */
    private String nombreFormulario;

    /** Descripción detallada del propósito y uso del formulario. */
    private String descripcion;

    /** Indica si el formulario está actualmente activo o disponible para su uso. */
    private boolean activo;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Formulario con valores predeterminados.
     */
    public Formulario() {
    }

    /**
     * Constructor para inicializar el identificador y el nombre del formulario.
     *
     * @param idFormulario Identificador único del formulario.
     * @param nombreFormulario Nombre descriptivo del formulario.
     */
    public Formulario(int idFormulario, String nombreFormulario) {
        this.idFormulario = idFormulario;
        this.nombreFormulario = nombreFormulario;
    }

    /**
     * Constructor completo para inicializar todos los atributos de un Formulario.
     *
     * @param idFormulario Identificador único del formulario.
     * @param nombreFormulario Nombre descriptivo del formulario.
     * @param descripcion Descripción detallada del formulario.
     * @param activo Estado de actividad del formulario (true si está disponible).
     */
    public Formulario(int idFormulario, String nombreFormulario, String descripcion, boolean activo) {
        this.idFormulario = idFormulario;
        this.nombreFormulario = nombreFormulario;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    /**
     * Obtiene el identificador único del formulario.
     *
     * @return El ID del formulario.
     */
    public int getIdFormulario() {
        return idFormulario;
    }

    /**
     * Establece el identificador único del formulario.
     *
     * @param idFormulario El nuevo ID del formulario.
     */
    public void setIdFormulario(int idFormulario) {
        this.idFormulario = idFormulario;
    }

    /**
     * Obtiene el nombre descriptivo del formulario.
     *
     * @return El nombre del formulario.
     */
    public String getNombreFormulario() {
        return nombreFormulario;
    }

    /**
     * Establece el nombre descriptivo del formulario.
     *
     * @param nombreFormulario El nuevo nombre del formulario.
     */
    public void setNombreFormulario(String nombreFormulario) {
        this.nombreFormulario = nombreFormulario;
    }

    /**
     * Obtiene la descripción detallada del formulario.
     *
     * @return La descripción del formulario.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción detallada del formulario.
     *
     * @param descripcion La nueva descripción del formulario.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Indica si el formulario está activo.
     *
     * @return {@code true} si el formulario está activo, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad del formulario.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}