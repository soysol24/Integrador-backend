package org.pi.dto;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información de una entrada del portafolio.
 * Esta estructura está optimizada para la capa de presentación, incluyendo datos de la imagen,
 * su categoría asociada y estadísticas de visualización.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PortafolioDTO {

    /** Identificador único de la imagen del portafolio. Anteriormente llamado idPortafolio. */
    private int idImagen;

    /** Título descriptivo de la imagen o trabajo. */
    private String titulo;

    /** Descripción detallada del trabajo realizado. */
    private String descripcion;

    /** URL o ruta de acceso a la imagen almacenada. */
    private String urlImagen;

    /** Nombre de la categoría asociada al trabajo (e.g., "Coloración", "Corte"). */
    private String categoria;

    /** Fecha y hora en que se subió la imagen. */
    private LocalDateTime fecha;

    /** Indica si esta entrada debe ser destacada en la galería principal. */
    private boolean destacado;

    /** Número de veces que esta entrada ha sido vista. */
    private int visitas;

    // Getters y Setters

    /** Obtiene el ID de la imagen. */
    public int getIdImagen() { return idImagen; }

    /** Establece el ID de la imagen. */
    public void setIdImagen(int idImagen) { this.idImagen = idImagen; }

    /** Obtiene el título. */
    public String getTitulo() { return titulo; }

    /** Establece el título. */
    public void setTitulo(String titulo) { this.titulo = titulo; }

    /** Obtiene la descripción. */
    public String getDescripcion() { return descripcion; }

    /** Establece la descripción. */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /** Obtiene la URL de la imagen. */
    public String getUrlImagen() { return urlImagen; }

    /** Establece la URL de la imagen. */
    public void setUrlImagen(String urlImagen) { this.urlImagen = urlImagen; }

    /** Obtiene el nombre de la categoría. */
    public String getCategoria() { return categoria; }

    /** Establece el nombre de la categoría. */
    public void setCategoria(String categoria) { this.categoria = categoria; }

    /** Obtiene la fecha de subida. */
    public LocalDateTime getFecha() { return fecha; }

    /** Establece la fecha de subida. */
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    /** Indica si la entrada es destacada. */
    public boolean isDestacado() { return destacado; }

    /** Establece el estado de destacado. */
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    /** Obtiene el número de visitas. */
    public int getVisitas() { return visitas; }

    /** Establece el número de visitas. */
    public void setVisitas(int visitas) { this.visitas = visitas; }
}