package org.pi.dto;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información completa y detallada
 * de un servicio ofrecido por el negocio.
 * Esta estructura combina la información básica del servicio con su categoría y métricas de calidad
 * (valoración promedio).
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ServicioDTO {

    /** Identificador único del servicio. */
    private int idServicio;

    /** Nombre del servicio (e.g., "Corte de Dama"). */
    private String nombre;

    /** Descripción detallada del servicio. */
    private String descripcion;

    /** Precio base del servicio. */
    private double precio;

    /** Duración estimada del servicio en minutos. */
    private int duracion;

    /** Nombre de la categoría a la que pertenece el servicio. */
    private String categoria;

    /** Indica si el servicio está activo y disponible para agendar. */
    private boolean activo;

    /** URL de la imagen o miniatura que representa el servicio. */
    private String imagenURL;

    /** Puntuación promedio de las valoraciones que ha recibido el servicio. */
    private double valoracionPromedio;

    /** Número total de valoraciones que ha recibido el servicio. */
    private int totalValoraciones;

    // Getters y Setters

    /** Obtiene el ID del servicio. */
    public int getIdServicio() { return idServicio; }

    /** Establece el ID del servicio. */
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    /** Obtiene el nombre del servicio. */
    public String getNombre() { return nombre; }

    /** Establece el nombre del servicio. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Obtiene la descripción. */
    public String getDescripcion() { return descripcion; }

    /** Establece la descripción. */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /** Obtiene el precio. */
    public double getPrecio() { return precio; }

    /** Establece el precio. */
    public void setPrecio(double precio) { this.precio = precio; }

    /** Obtiene la duración en minutos. */
    public int getDuracion() { return duracion; }

    /** Establece la duración en minutos. */
    public void setDuracion(int duracion) { this.duracion = duracion; }

    /** Obtiene el nombre de la categoría. */
    public String getCategoria() { return categoria; }

    /** Establece el nombre de la categoría. */
    public void setCategoria(String categoria) { this.categoria = categoria; }

    /** Indica si el servicio está activo. */
    public boolean isActivo() { return activo; }

    /** Establece el estado de actividad. */
    public void setActivo(boolean activo) { this.activo = activo; }

    /** Obtiene la URL de la imagen. */
    public String getImagenURL() { return imagenURL; }

    /** Establece la URL de la imagen. */
    public void setImagenURL(String imagenURL) { this.imagenURL = imagenURL; }

    /** Obtiene la valoración promedio. */
    public double getValoracionPromedio() { return valoracionPromedio; }

    /** Establece la valoración promedio. */
    public void setValoracionPromedio(double valoracionPromedio) { this.valoracionPromedio = valoracionPromedio; }

    /** Obtiene el total de valoraciones. */
    public int getTotalValoraciones() { return totalValoraciones; }

    /** Establece el total de valoraciones. */
    public void setTotalValoraciones(int totalValoraciones) { this.totalValoraciones = totalValoraciones; }
}