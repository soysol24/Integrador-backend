package org.pi.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información detallada de una valoración o reseña.
 * Esta estructura incluye la puntuación, el comentario, el cliente autor y el servicio valorado,
 * facilitando la visualización en la capa de presentación.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ValoracionDTO {

    /** Identificador único de la valoración. */
    private int idValoracion;

    /** Puntuación numérica otorgada, utilizando {@link BigDecimal} para precisión decimal. */
    private BigDecimal calificacion;

    /** Contenido textual del comentario o reseña. */
    private String comentario;

    /** Fecha y hora en que se registró la valoración. */
    private LocalDateTime fecha;

    /** Información concisa del cliente que realizó la valoración. */
    private ClienteDTO cliente;

    /** Información concisa del servicio que fue valorado. */
    private ServicioDTO servicio;

    // Getters y Setters

    /** Obtiene el ID de la valoración. */
    public int getIdValoracion() { return idValoracion; }

    /** Establece el ID de la valoración. */
    public void setIdValoracion(int idValoracion) { this.idValoracion = idValoracion; }

    /** Obtiene la calificación. */
    public BigDecimal getCalificacion() { return calificacion; }

    /** Establece la calificación. */
    public void setCalificacion(BigDecimal calificacion) { this.calificacion = calificacion; }

    /** Obtiene el comentario. */
    public String getComentario() { return comentario; }

    /** Establece el comentario. */
    public void setComentario(String comentario) { this.comentario = comentario; }

    /** Obtiene la fecha de la valoración. */
    public LocalDateTime getFecha() { return fecha; }

    /** Establece la fecha de la valoración. */
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    /** Obtiene el DTO del cliente autor. */
    public ClienteDTO getCliente() { return cliente; }

    /** Establece el DTO del cliente autor. */
    public void setCliente(ClienteDTO cliente) { this.cliente = cliente; }

    /** Obtiene el DTO del servicio valorado. */
    public ServicioDTO getServicio() { return servicio; }

    /** Establece el DTO del servicio valorado. */
    public void setServicio(ServicioDTO servicio) { this.servicio = servicio; }

    /**
     * DTO anidado para transferir información esencial del cliente asociado a la valoración.
     */
    public static class ClienteDTO {

        /** Identificador único del cliente. */
        private int idCliente;

        /** Nombre del cliente. */
        private String nombre;

        /** Obtiene el ID del cliente. */
        public int getIdCliente() { return idCliente; }

        /** Establece el ID del cliente. */
        public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

        /** Obtiene el nombre. */
        public String getNombre() { return nombre; }

        /** Establece el nombre. */
        public void setNombre(String nombre) { this.nombre = nombre; }
    }

    /**
     * DTO anidado para transferir información esencial del servicio que fue objeto de la valoración.
     */
    public static class ServicioDTO {

        /** Identificador único del servicio. */
        private int idServicio;

        /** Nombre del servicio. */
        private String nombre;

        /** Obtiene el ID del servicio. */
        public int getIdServicio() { return idServicio; }

        /** Establece el ID del servicio. */
        public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

        /** Obtiene el nombre del servicio. */
        public String getNombre() { return nombre; }

        /** Establece el nombre del servicio. */
        public void setNombre(String nombre) { this.nombre = nombre; }
    }
}