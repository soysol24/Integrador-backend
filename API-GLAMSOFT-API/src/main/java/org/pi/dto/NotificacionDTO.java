package org.pi.dto;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información de una notificación
 * a la capa de presentación.
 * Esta estructura contiene el contenido del mensaje, el tipo de alerta, y el estado
 * de lectura de la notificación por parte del usuario.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class NotificacionDTO {

    /** Identificador único de la notificación. */
    private Integer idNotificacion;

    /** Identificador del usuario receptor de la notificación. */
    private Integer idUsuario;

    /** Tipo de notificación (e.g., "ALERTA", "CITA_APROBADA"). */
    private String tipo;

    /** Título conciso de la notificación. */
    private String titulo;

    /** Mensaje completo de la notificación. */
    private String mensaje;

    /** Identificador opcional de la cita asociada con esta notificación. */
    private Integer idCita;

    /** Indica si la notificación ha sido marcada como leída. */
    private Boolean leida;

    /** Fecha y hora en que la notificación fue creada. */
    private LocalDateTime fechaCreacion;

    // Getters y Setters

    /** Obtiene el ID de la notificación. */
    public Integer getIdNotificacion() {
        return idNotificacion;
    }

    /** Establece el ID de la notificación. */
    public void setIdNotificacion(Integer idNotificacion) {
        this.idNotificacion = idNotificacion;
    }

    /** Obtiene el ID del usuario receptor. */
    public Integer getIdUsuario() {
        return idUsuario;
    }

    /** Establece el ID del usuario receptor. */
    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    /** Obtiene el tipo de notificación. */
    public String getTipo() {
        return tipo;
    }

    /** Establece el tipo de notificación. */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /** Obtiene el título. */
    public String getTitulo() {
        return titulo;
    }

    /** Establece el título. */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /** Obtiene el mensaje completo. */
    public String getMensaje() {
        return mensaje;
    }

    /** Establece el mensaje completo. */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /** Obtiene el ID de la cita asociada. */
    public Integer getIdCita() {
        return idCita;
    }

    /** Establece el ID de la cita asociada. */
    public void setIdCita(Integer idCita) {
        this.idCita = idCita;
    }

    /** Indica si la notificación está leída. */
    public Boolean getLeida() {
        return leida;
    }

    /** Establece el estado de lectura. */
    public void setLeida(Boolean leida) {
        this.leida = leida;
    }

    /** Obtiene la fecha de creación. */
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    /** Establece la fecha de creación. */
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}