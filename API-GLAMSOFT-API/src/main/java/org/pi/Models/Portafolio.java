package org.pi.Models;

import java.time.LocalDateTime;

/**
 * Representa un elemento visual o una imagen dentro del portafolio de un estilista.
 * Se utiliza para mostrar ejemplos de trabajos realizados, asociado a una categoría y estilista específico.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Portafolio {

    /** Identificador único de la imagen o elemento del portafolio. */
    private int idImagen;

    /** Título descriptivo para la imagen del portafolio. */
    private String titulo;

    /** URL o ruta donde se almacena la imagen. */
    private String url;

    /** Descripción detallada del trabajo mostrado en la imagen. */
    private String descripcion;

    /** Fecha y hora en que la imagen fue subida al sistema. */
    private LocalDateTime fechaSubida;

    /** Identificador del estilista dueño de este trabajo. */
    private int idEstilista;

    /** Identificador opcional de la categoría a la que pertenece este trabajo (e.g., Corte, Coloración). */
    private Integer idCategoria;

    /** Indica si este elemento debe ser destacado o mostrado en la galería principal (true si es destacado). */
    private boolean destacado;


    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Portafolio.
     */
    public Portafolio() {
    }

    /**
     * Constructor utilizado para inicializar un elemento de portafolio con sus datos principales.
     *
     * @param idImagen Identificador único de la imagen.
     * @param titulo Título de la imagen.
     * @param url URL o ruta de almacenamiento de la imagen.
     * @param descripcion Descripción del trabajo.
     * @param fechaSubida Fecha y hora de subida.
     * @param idEstilista ID del estilista dueño del trabajo.
     */
    public Portafolio(int idImagen, String titulo, String url, String descripcion, LocalDateTime fechaSubida, int idEstilista) {
        this.idImagen = idImagen;
        this.titulo = titulo;
        this.url = url;
        this.descripcion = descripcion;
        this.fechaSubida = fechaSubida;
        this.idEstilista = idEstilista;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único de la imagen del portafolio.
     *
     * @return El ID de la imagen.
     */
    public int getIdImagen() {
        return idImagen;
    }

    /**
     * Establece el identificador único de la imagen del portafolio.
     *
     * @param idImagen El nuevo ID de la imagen.
     */
    public void setIdImagen(int idImagen) {
        this.idImagen = idImagen;
    }

    /**
     * Obtiene el título de la imagen del portafolio.
     *
     * @return El título.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el título de la imagen del portafolio.
     *
     * @param titulo El nuevo título.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene la URL o ruta de la imagen.
     *
     * @return La URL de la imagen.
     */
    public String getUrl() {
        return url;
    }

    /**
     * Establece la URL o ruta de la imagen.
     *
     * @param url La nueva URL de la imagen.
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Obtiene la descripción detallada del trabajo.
     *
     * @return La descripción del trabajo.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción detallada del trabajo.
     *
     * @param descripcion La nueva descripción del trabajo.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la fecha y hora en que se subió la imagen.
     *
     * @return El objeto {@link LocalDateTime} de la fecha de subida.
     */
    public LocalDateTime getFechaSubida() {
        return fechaSubida;
    }

    /**
     * Establece la fecha y hora en que se subió la imagen.
     *
     * @param fechaSubida La nueva fecha y hora de subida.
     */
    public void setFechaSubida(LocalDateTime fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    /**
     * Obtiene el identificador del estilista asociado.
     *
     * @return El ID del estilista.
     */
    public int getIdEstilista() {
        return idEstilista;
    }

    /**
     * Establece el identificador del estilista asociado.
     *
     * @param idEstilista El nuevo ID del estilista.
     */
    public void setIdEstilista(int idEstilista) {
        this.idEstilista = idEstilista;
    }

    /**
     * Obtiene el identificador opcional de la categoría del trabajo.
     *
     * @return El ID de la categoría, o {@code null} si no está categorizado.
     */
    public Integer getIdCategoria() {
        return idCategoria;
    }

    /**
     * Establece el identificador opcional de la categoría del trabajo.
     *
     * @param idCategoria El nuevo ID de la categoría.
     */
    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    /**
     * Indica si el elemento del portafolio es destacado.
     *
     * @return {@code true} si es destacado, {@code false} en caso contrario.
     */
    public boolean isDestacado() {
        return destacado;
    }

    /**
     * Establece si el elemento del portafolio es destacado.
     *
     * @param destacado El nuevo estado de destacado.
     */
    public void setDestacado(boolean destacado) {
        this.destacado = destacado;
    }
}