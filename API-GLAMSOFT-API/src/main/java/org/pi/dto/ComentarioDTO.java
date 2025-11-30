package org.pi.dto;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información detallada de un comentario o reseña.
 * Esta estructura incluye la referencia al cliente que lo escribió y a la cita asociada,
 * facilitando la visualización en la capa de presentación.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ComentarioDTO {

    /** Identificador único del comentario. */
    private int idComentario;

    /** Contenido textual del comentario. */
    private String contenido;

    /** Fecha y hora en que se registró el comentario. */
    private LocalDateTime fecha;

    /** Información concisa del cliente que realizó el comentario. */
    private ClienteDTO cliente;

    /** Información concisa de la cita a la que se asocia el comentario. */
    private CitaDTO cita;

    // Getters y Setters

    /** Obtiene el ID del comentario. */
    public int getIdComentario() { return idComentario; }

    /** Establece el ID del comentario. */
    public void setIdComentario(int idComentario) { this.idComentario = idComentario; }

    /** Obtiene el contenido textual. */
    public String getContenido() { return contenido; }

    /** Establece el contenido textual. */
    public void setContenido(String contenido) { this.contenido = contenido; }

    /** Obtiene la fecha de registro. */
    public LocalDateTime getFecha() { return fecha; }

    /** Establece la fecha de registro. */
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    /** Obtiene el DTO del cliente. */
    public ClienteDTO getCliente() { return cliente; }

    /** Establece el DTO del cliente. */
    public void setCliente(ClienteDTO cliente) { this.cliente = cliente; }

    /** Obtiene el DTO de la cita. */
    public CitaDTO getCita() { return cita; }

    /** Establece el DTO de la cita. */
    public void setCita(CitaDTO cita) { this.cita = cita; }

    /**
     * DTO anidado para transferir información esencial del cliente asociado a un comentario.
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
     * DTO anidado para transferir información esencial de la cita asociada a un comentario.
     */
    public static class CitaDTO {

        /** Identificador único de la cita. */
        private int idCita;

        /** Nombre o descripción de los servicios de la cita (puede ser una cadena concatenada). */
        private String servicio;

        /** Obtiene el ID de la cita. */
        public int getIdCita() { return idCita; }

        /** Establece el ID de la cita. */
        public void setIdCita(int idCita) { this.idCita = idCita; }

        /** Obtiene el nombre del servicio o servicios. */
        public String getServicio() { return servicio; }

        /** Establece el nombre del servicio o servicios. */
        public void setServicio(String servicio) { this.servicio = servicio; }
    }
}