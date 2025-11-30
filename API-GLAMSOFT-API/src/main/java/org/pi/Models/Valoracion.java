package org.pi.Models;

import java.math.BigDecimal;

/**
 * Representa la valoración o reseña que un cliente otorga a un servicio específico
 * después de una cita. Incluye la puntuación numérica y un comentario opcional.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Valoracion {

    /** Identificador único de la valoración. */
    private int idValoracion;

    /** Puntuación otorgada por el cliente, utilizando {@link BigDecimal} para precisión decimal. */
    private BigDecimal puntuacion;

    /** Comentario o reseña textual proporcionada por el cliente. */
    private String comentario;

    /** Identificador de la cita específica a la que está asociada esta valoración. */
    private int idCita;

    /** Identificador del cliente que realizó la valoración. */
    private int idCliente;

    /** Identificador del servicio que fue valorado. */
    private int idServicio;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Valoracion.
     */
    public Valoracion() {
    }

    /**
     * Constructor completo para inicializar todos los atributos de una Valoración.
     *
     * @param idValoracion Identificador único de la valoración.
     * @param puntuacion La puntuación numérica otorgada.
     * @param comentario El comentario o reseña textual.
     * @param idCita El ID de la cita asociada.
     * @param idCliente El ID del cliente que valora.
     * @param idServicio El ID del servicio valorado.
     */
    public Valoracion(int idValoracion, BigDecimal puntuacion, String comentario, int idCita, int idCliente, int idServicio) {
        this.idValoracion = idValoracion;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.idCita = idCita;
        this.idCliente = idCliente;
        this.idServicio = idServicio;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único de la valoración.
     *
     * @return El ID de la valoración.
     */
    public int getIdValoracion() {
        return idValoracion;
    }

    /**
     * Establece el identificador único de la valoración.
     *
     * @param idValoracion El nuevo ID de la valoración.
     */
    public void setIdValoracion(int idValoracion) {
        this.idValoracion = idValoracion;
    }

    /**
     * Obtiene la puntuación numérica de la valoración.
     *
     * @return El objeto {@link BigDecimal} con la puntuación.
     */
    public BigDecimal getPuntuacion() {
        return puntuacion;
    }

    /**
     * Establece la puntuación numérica de la valoración.
     *
     * @param puntuacion El nuevo objeto {@link BigDecimal} con la puntuación.
     */
    public void setPuntuacion(BigDecimal puntuacion) {
        this.puntuacion = puntuacion;
    }

    /**
     * Obtiene el comentario o reseña textual.
     *
     * @return La cadena de texto del comentario.
     */
    public String getComentario() {
        return comentario;
    }

    /**
     * Establece el comentario o reseña textual.
     *
     * @param comentario La nueva cadena de texto del comentario.
     */
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    /**
     * Obtiene el identificador de la cita asociada.
     *
     * @return El ID de la cita.
     */
    public int getIdCita() {
        return idCita;
    }

    /**
     * Establece el identificador de la cita asociada.
     *
     * @param idCita El nuevo ID de la cita.
     */
    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    /**
     * Obtiene el identificador del cliente que realizó la valoración.
     *
     * @return El ID del cliente.
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el identificador del cliente que realizó la valoración.
     *
     * @param idCliente El nuevo ID del cliente.
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * Obtiene el identificador del servicio que fue valorado.
     *
     * @return El ID del servicio.
     */
    public int getIdServicio() {
        return idServicio;
    }

    /**
     * Establece el identificador del servicio que fue valorado.
     *
     * @param idServicio El nuevo ID del servicio.
     */
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
}