package org.pi.Models;

/**
 * Representa una categoría de servicio (e.g., Cortes, Coloración, Manicure).
 * Esta clase es utilizada para clasificar los {@link Servicio}s ofrecidos por el negocio.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Categoria {

    /** Identificador único de la categoría. */
    private int idCategoria;

    /** Nombre descriptivo de la categoría. */
    private String nombreCategoria;

    /** Descripción opcional de la categoría. */
    private String descripcion;

    /** Indica si la categoría está activa y visible en el sistema. */
    private boolean activo;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Categoria.
     */
    public Categoria() {
    }

    /**
     * Constructor para inicializar una categoría con solo el nombre.
     *
     * @param nombreCategoria Nombre descriptivo de la categoría.
     */
    public Categoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    /**
     * Constructor para inicializar una categoría con ID y nombre.
     *
     * @param idCategoria Identificador único de la categoría.
     * @param nombreCategoria Nombre descriptivo de la categoría.
     */
    public Categoria(int idCategoria, String nombreCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    /**
     * Constructor para inicializar una nueva categoría antes de ser persistida.
     *
     * @param nombreCategoria Nombre descriptivo de la categoría.
     * @param descripcion Descripción opcional de la categoría.
     * @param activo Estado de actividad de la categoría.
     */
    public Categoria(String nombreCategoria, String descripcion, boolean activo) {
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    /**
     * Constructor completo para inicializar todos los atributos de la clase.
     *
     * @param idCategoria Identificador único de la categoría.
     * @param nombreCategoria Nombre descriptivo de la categoría.
     * @param descripcion Descripción opcional de la categoría.
     * @param activo Estado de actividad de la categoría.
     */
    public Categoria(int idCategoria, String nombreCategoria, String descripcion, boolean activo) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único de la categoría.
     *
     * @return El ID de la categoría.
     */
    public int getIdCategoria() {
        return idCategoria;
    }

    /**
     * Establece el identificador único de la categoría.
     *
     * @param idCategoria El nuevo ID de la categoría.
     */
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    /**
     * Obtiene el nombre descriptivo de la categoría.
     *
     * @return El nombre de la categoría.
     */
    public String getNombreCategoria() {
        return nombreCategoria;
    }

    /**
     * Establece el nombre descriptivo de la categoría.
     *
     * @param nombreCategoria El nuevo nombre de la categoría.
     */
    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    /**
     * Obtiene la descripción de la categoría.
     *
     * @return La descripción de la categoría.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción de la categoría.
     *
     * @param descripcion La nueva descripción de la categoría.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Indica si la categoría está activa.
     *
     * @return {@code true} si la categoría está activa, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad de la categoría.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}