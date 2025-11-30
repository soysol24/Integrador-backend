package org.pi.Models;

/**
 * Representa un servicio ofrecido por el salón o estilista (e.g., "Corte de Cabello", "Manicure").
 * Contiene información sobre su precio, duración, descripción y su categorización.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Servicio {

    /** Identificador único del servicio. */
    private int idServicio;

    /** URL de la imagen o miniatura que representa el servicio. */
    private String imagenURL;

    /** Nombre descriptivo del servicio. */
    private String nombreServicio;

    /** Duración estimada del servicio en minutos. */
    private int duracionMinutos;

    /** Costo base del servicio. */
    private double precio;

    /** Descripción detallada de lo que incluye el servicio. */
    private String descripcion;

    /** Identificador de la categoría a la que pertenece el servicio (e.g., Cortes, Color, Uñas). */
    private int idCategoria;

    /** Identificador opcional del formulario de preguntas pre-cita asociado al servicio. */
    private Integer idFormulario; // Cambiado a Integer para permitir nulos

    /** Indica si el servicio está activo y disponible para ser reservado. */
    private boolean activo;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Servicio.
     */
    public Servicio() {
    }

    /**
     * Constructor que inicializa únicamente el nombre del servicio.
     *
     * @param nombreServicio Nombre del servicio.
     */
    public Servicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    /**
     * Constructor utilizado para inicializar los datos básicos del servicio (sin ID).
     *
     * @param imagenURL URL de la imagen del servicio.
     * @param nombreServicio Nombre del servicio.
     * @param duracionMinutos Duración del servicio en minutos.
     * @param precio Precio del servicio.
     * @param descripcion Descripción del servicio.
     */
    public Servicio(String imagenURL, String nombreServicio, int duracionMinutos, double precio, String descripcion) {
        this.imagenURL = imagenURL;
        this.nombreServicio = nombreServicio;
        this.duracionMinutos = duracionMinutos;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    /**
     * Constructor completo para inicializar todos los atributos del servicio.
     *
     * @param idServicio Identificador único del servicio.
     * @param imagenURL URL de la imagen.
     * @param nombreServicio Nombre del servicio.
     * @param duracionMinutos Duración en minutos.
     * @param precio Precio del servicio.
     * @param descripcion Descripción detallada.
     * @param idCategoria ID de la categoría a la que pertenece.
     * @param idFormulario ID del formulario asociado (puede ser nulo).
     * @param activo Estado de actividad del servicio.
     */
    public Servicio(int idServicio, String imagenURL,
                    String nombreServicio, int duracionMinutos, double precio, String descripcion, int idCategoria, Integer idFormulario, boolean activo) {
        this.idServicio = idServicio;
        this.imagenURL = imagenURL;
        this.nombreServicio = nombreServicio;
        this.duracionMinutos = duracionMinutos;
        this.precio = precio;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
        this.idFormulario = idFormulario;
        this.activo = activo;
    }

    /**
     * Constructor que inicializa el ID, nombre y descripción del servicio.
     *
     * @param idServicio Identificador único del servicio.
     * @param nombreServicio Nombre del servicio.
     * @param descripcion Descripción detallada.
     */
    public Servicio(int idServicio, String nombreServicio, String descripcion) {
        this.idServicio = idServicio;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
    }

    /**
     * Constructor que inicializa el nombre, precio y descripción del servicio.
     *
     * @param nombreServicio Nombre del servicio.
     * @param precio Precio del servicio.
     * @param descripcion Descripción detallada.
     */
    public Servicio(String nombreServicio, double precio, String descripcion) {
        this.nombreServicio = nombreServicio;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único del servicio.
     *
     * @return El ID del servicio.
     */
    public int getIdServicio() {
        return idServicio;
    }

    /**
     * Establece el identificador único del servicio.
     *
     * @param idServicio El nuevo ID del servicio.
     */
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    /**
     * Obtiene la URL de la imagen asociada al servicio.
     *
     * @return La URL de la imagen.
     */
    public String getImagenURL() {
        return imagenURL;
    }

    /**
     * Establece la URL de la imagen asociada al servicio.
     *
     * @param imagenURL La nueva URL de la imagen.
     */
    public void setImagenURL(String imagenURL) {
        this.imagenURL = imagenURL;
    }

    /**
     * Obtiene el nombre del servicio.
     *
     * @return El nombre del servicio.
     */
    public String getNombreServicio() {
        return nombreServicio;
    }

    /**
     * Establece el nombre del servicio.
     *
     * @param nombreServicio El nuevo nombre del servicio.
     */
    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    /**
     * Obtiene la duración estimada del servicio en minutos.
     *
     * @return La duración en minutos.
     */
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    /**
     * Establece la duración estimada del servicio en minutos.
     *
     * @param duracionMinutos La nueva duración en minutos.
     */
    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    /**
     * Obtiene el precio base del servicio.
     *
     * @return El precio del servicio.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio base del servicio.
     *
     * @param precio El nuevo precio del servicio.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Obtiene la descripción detallada del servicio.
     *
     * @return La descripción del servicio.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción detallada del servicio.
     *
     * @param descripcion La nueva descripción del servicio.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el identificador de la categoría a la que pertenece el servicio.
     *
     * @return El ID de la categoría.
     */
    public int getIdCategoria() {
        return idCategoria;
    }

    /**
     * Establece el identificador de la categoría a la que pertenece el servicio.
     *
     * @param idCategoria El nuevo ID de la categoría.
     */
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    /**
     * Obtiene el identificador opcional del formulario asociado al servicio.
     *
     * @return El ID del formulario, o {@code null} si no tiene uno.
     */
    public Integer getIdFormulario() {
        return idFormulario;
    }

    /**
     * Establece el identificador opcional del formulario asociado al servicio.
     *
     * @param idFormulario El nuevo ID del formulario.
     */
    public void setIdFormulario(Integer idFormulario) {
        this.idFormulario = idFormulario;
    }

    /**
     * Indica si el servicio está activo y disponible.
     *
     * @return {@code true} si está activo, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad del servicio.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}