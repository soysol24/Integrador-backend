package org.pi.Models;

import java.time.LocalDateTime;

/**
 * Representa una notificación dirigida a un usuario específico dentro del sistema.
 * Se utiliza para informar al usuario sobre eventos importantes como cambios en citas,
 * recordatorios o mensajes del sistema.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Notificacion {

    /** Identificador único de la notificación. */
    private int idNotificacion;

    /** Identificador del usuario al que está dirigida esta notificación. */
    private int idUsuario;

    /** Tipo de la notificación (e.g., "RECORDATORIO", "ESTADO_CITA", "SISTEMA"). */
    private String tipo;

    /** Título conciso que resume el contenido de la notificación. */
    private String titulo;

    /** Contenido completo del mensaje de la notificación. */
    private String mensaje;

    /** Identificador opcional de la cita asociada con esta notificación (puede ser nulo). */
    private Integer idCita;

    /** Indica si el usuario ha leído la notificación (true) o si es nueva (false). */
    private boolean leida;

    /** Marca de tiempo que indica cuándo se creó la notificación. */
    private LocalDateTime fechaCreacion;

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Notificacion.
     */
    public Notificacion() {
    }

    // Nota: No se proporcionaron constructores adicionales con parámetros,
    // por lo que solo se documentan los getters y setters, y el constructor por defecto.

    // Getters y Setters

    /**
     * Obtiene el identificador único de la notificación.
     *
     * @return El ID de la notificación.
     */
    public int getIdNotificacion() {
        return idNotificacion;
    }

    /**
     * Establece el identificador único de la notificación.
     *
     * @param idNotificacion El nuevo ID de la notificación.
     */
    public void setIdNotificacion(int idNotificacion) {
        this.idNotificacion = idNotificacion;
    }

    /**
     * Obtiene el identificador del usuario al que va dirigida la notificación.
     *
     * @return El ID del usuario.
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el identificador del usuario al que va dirigida la notificación.
     *
     * @param idUsuario El nuevo ID del usuario.
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el tipo de la notificación (e.g., "RECORDATORIO").
     *
     * @return El tipo de la notificación.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo de la notificación.
     *
     * @param tipo El nuevo tipo de notificación.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene el título de la notificación.
     *
     * @return El título de la notificación.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el título de la notificación.
     *
     * @param titulo El nuevo título de la notificación.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene el mensaje o contenido completo de la notificación.
     *
     * @return El mensaje de la notificación.
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * Establece el mensaje o contenido completo de la notificación.
     *
     * @param mensaje El nuevo mensaje de la notificación.
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     * Obtiene el identificador opcional de la cita asociada.
     *
     * @return El ID de la cita asociada, o {@code null} si no aplica.
     */
    public Integer getIdCita() {
        return idCita;
    }

    /**
     * Establece el identificador opcional de la cita asociada.
     *
     * @param idCita El nuevo ID de la cita asociada.
     */
    public void setIdCita(Integer idCita) {
        this.idCita = idCita;
    }

    /**
     * Indica si la notificación ha sido marcada como leída.
     *
     * @return {@code true} si está leída, {@code false} en caso contrario.
     */
    public boolean isLeida() {
        return leida;
    }

    /**
     * Establece el estado de lectura de la notificación.
     *
     * @param leida El nuevo estado de lectura.
     */
    public void setLeida(boolean leida) {
        this.leida = leida;
    }

    /**
     * Obtiene la fecha y hora de creación de la notificación.
     *
     * @return El objeto {@link LocalDateTime} de la fecha de creación.
     */
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * Establece la fecha y hora de creación de la notificación.
     *
     * @param fechaCreacion La nueva fecha y hora de creación.
     */
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}