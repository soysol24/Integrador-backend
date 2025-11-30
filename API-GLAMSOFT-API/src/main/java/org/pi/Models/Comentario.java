package org.pi.Models;

import java.time.LocalDateTime;

/**
 * Representa un comentario o reseña realizada por un cliente
 * asociada a una cita de servicio específica.
 *
 * @author [Mariana Alvarado]
 * @version 1.0
 */
public class Comentario {

    /** Identificador único del comentario. */
    private int idComentario;

    /** Contenido textual del comentario o la reseña. */
    private String comentario;

    /** Marca de tiempo que indica la fecha y hora en que se creó el comentario. */
    private LocalDateTime fechaComentario;

    /** Identificador de la cita a la que está asociado este comentario. */
    private int idCita;

    /** Identificador del cliente que realizó el comentario. */
    private int idCliente;

    /** Correo electrónico del cliente que realizó el comentario (opcionalmente utilizado para visualización). */
    private String emailCliente;


    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Comentario con valores predeterminados.
     */
    public Comentario() {
    }

    /**
     * Constructor completo para inicializar todos los atributos de la clase Comentario.
     *
     * @param idComentario Identificador único del comentario.
     * @param comentario El contenido textual del comentario.
     * @param fechaComentario La fecha y hora de creación del comentario.
     * @param idCita El ID de la cita asociada.
     * @param idCliente El ID del cliente que realizó el comentario.
     * @param emailCliente El correo electrónico del cliente.
     */
    public Comentario(int idComentario, String comentario, LocalDateTime fechaComentario, int idCita, int idCliente, String emailCliente) {
        this.idComentario = idComentario;
        this.comentario = comentario;
        this.fechaComentario = fechaComentario;
        this.idCita = idCita;
        this.idCliente = idCliente;
        this.emailCliente = emailCliente;
    }

    /**
     * Constructor para inicializar la mayoría de los atributos de la clase Comentario, excluyendo el email del cliente.
     *
     * @param idComentario Identificador único del comentario.
     * @param comentario El contenido textual del comentario.
     * @param fechaComentario La fecha y hora de creación del comentario.
     * @param idCita El ID de la cita asociada.
     * @param idCliente El ID del cliente que realizó el comentario.
     */
    public Comentario(int idComentario, String comentario, LocalDateTime fechaComentario, int idCita, int idCliente) {
        this.idComentario = idComentario;
        this.comentario = comentario;
        this.fechaComentario = fechaComentario;
        this.idCita = idCita;
        this.idCliente = idCliente;
    }

    /**
     * Obtiene el correo electrónico del cliente asociado al comentario.
     *
     * @return El email del cliente.
     */
    public String getEmailCliente() {
        return emailCliente;
    }

    /**
     * Establece el correo electrónico del cliente asociado al comentario.
     *
     * @param emailCliente El nuevo email del cliente.
     */
    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    /**
     * Obtiene el identificador único del comentario.
     *
     * @return El ID del comentario.
     */
    public int getIdComentario() {
        return idComentario;
    }

    /**
     * Establece el identificador único del comentario.
     *
     * @param idComentario El nuevo ID del comentario.
     */
    public void setIdComentario(int idComentario) {
        this.idComentario = idComentario;
    }

    /**
     * Obtiene el contenido textual del comentario.
     *
     * @return El contenido del comentario.
     */
    public String getComentario() {
        return comentario;
    }

    /**
     * Establece el contenido textual del comentario.
     *
     * @param comentario El nuevo contenido del comentario.
     */
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    /**
     * Obtiene la fecha y hora en que se realizó el comentario.
     *
     * @return El objeto {@link LocalDateTime} de la fecha del comentario.
     */
    public LocalDateTime getFechaComentario() {
        return fechaComentario;
    }

    /**
     * Establece la fecha y hora en que se realizó el comentario.
     *
     * @param fechaComentario El nuevo objeto {@link LocalDateTime} de la fecha.
     */
    public void setFechaComentario(LocalDateTime fechaComentario) {
        this.fechaComentario = fechaComentario;
    }

    /**
     * Obtiene el identificador de la cita asociada a este comentario.
     *
     * @return El ID de la cita.
     */
    public int getIdCita() {
        return idCita;
    }

    /**
     * Establece el identificador de la cita asociada a este comentario.
     *
     * @param idCita El nuevo ID de la cita.
     */
    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    /**
     * Obtiene el identificador del cliente que realizó el comentario.
     *
     * @return El ID del cliente.
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el identificador del cliente que realizó el comentario.
     *
     * @param idCliente El nuevo ID del cliente.
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
}