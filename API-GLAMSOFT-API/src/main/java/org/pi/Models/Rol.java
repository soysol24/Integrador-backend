package org.pi.Models;

/**
 * Representa un rol de usuario dentro del sistema (e.g., Administrador, Estilista, Cliente).
 * Los roles se utilizan para gestionar los permisos y las capacidades de acceso de cada {@link Usuario}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Rol {

    /** Identificador único del rol. */
    private int idRol;

    /** Nombre descriptivo del rol (e.g., "Administrador", "Cliente"). */
    private String nombreRol;

    /** Descripción detallada de las responsabilidades y permisos asociados al rol. */
    private String descripcion;

    /** Indica si el rol está activo y puede ser asignado a nuevos usuarios. */
    private boolean activo;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Rol con valores predeterminados.
     */
    public Rol() {
    }

    /**
     * Constructor para inicializar el identificador y el nombre de un rol.
     *
     * @param idRol Identificador único del rol.
     * @param nombreRol Nombre descriptivo del rol.
     */
    public Rol(int idRol, String nombreRol) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
    }

    /**
     * Constructor completo para inicializar todos los atributos de un Rol.
     *
     * @param idRol Identificador único del rol.
     * @param nombreRol Nombre descriptivo del rol.
     * @param descripcion Descripción detallada del rol.
     * @param activo Estado de actividad del rol (true si está disponible).
     */
    public Rol(int idRol, String nombreRol, String descripcion, boolean activo) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único del rol.
     *
     * @return El ID del rol.
     */
    public int getIdRol() {
        return idRol;
    }

    /**
     * Establece el identificador único del rol.
     *
     * @param idRol El nuevo ID del rol.
     */
    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    /**
     * Obtiene el nombre descriptivo del rol.
     *
     * @return El nombre del rol.
     */
    public String getNombreRol() {
        return nombreRol;
    }

    /**
     * Establece el nombre descriptivo del rol.
     *
     * @param nombreRol El nuevo nombre del rol.
     */
    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    /**
     * Obtiene la descripción detallada del rol.
     *
     * @return La descripción del rol.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción detallada del rol.
     *
     * @param descripcion La nueva descripción del rol.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Indica si el rol está activo.
     *
     * @return {@code true} si el rol está activo, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad del rol.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}