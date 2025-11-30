package org.pi.Models;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Representa una cita agendada en el sistema.
 * Contiene toda la información relevante sobre la reserva, incluyendo
 * su estado, fechas, y los IDs de los participantes (cliente y estilista)
 * y los servicios asociados.
 *
 * @author [Mariana Alvarado]
 * @version 1.0
 */
public class Cita {

    /** Identificador único de la cita. */
    private int idCita;

    /** El estado actual de la cita (e.g., "PENDIENTE", "CONFIRMADA", "CANCELADA", "COMPLETADA"). */
    private String estadoCita;

    /** La fecha y hora programada para el inicio de la cita. */
    private LocalDateTime fechaHoraCita;

    /** La fecha y hora en que el cliente solicitó la cita inicialmente. */
    private LocalDateTime fechaSolicitudCita;

    /** Notas o comentarios adicionales proporcionados por el cliente o el estilista. */
    private String notas;

    /** El identificador del cliente que reservó la cita. */
    private int idCliente;

    /** El identificador del estilista asignado para realizar los servicios. */
    private int idEstilista;

    /** Una lista de IDs de los servicios específicos que se realizarán durante esta cita. */
    private List<Integer> servicios;

    //CONSTRUCTORES

    /**
     * Constructor por defecto de la clase Cita.
     * Inicializa una nueva instancia de Cita con valores predeterminados.
     */
    public Cita() {
    }

    /**
     * Constructor completo para inicializar todos los atributos de una Cita.
     *
     * @param idCita Identificador único de la cita.
     * @param estadoCita El estado actual de la cita (e.g., "PENDIENTE").
     * @param fechaHoraCita La fecha y hora programada para la cita.
     * @param fechaSolicitudCita La fecha y hora en que se solicitó la cita.
     * @param notas Notas o comentarios adicionales sobre la cita.
     * @param idCliente El ID del cliente que reserva la cita.
     * @param idEstilista El ID del estilista asignado.
     * @param servicios Una lista de IDs de los servicios a realizar.
     */
    public Cita(int idCita, String estadoCita, LocalDateTime fechaHoraCita,
                LocalDateTime fechaSolicitudCita, String notas, int idCliente, int idEstilista, List<Integer> servicios) {
        this.idCita = idCita;
        this.estadoCita = estadoCita;
        this.fechaHoraCita = fechaHoraCita;
        this.fechaSolicitudCita = fechaSolicitudCita;
        this.notas = notas;
        this.idCliente = idCliente;
        this.idEstilista = idEstilista;
        this.servicios = servicios;
    }

    //GETTERS AND SETTERS

    /**
     * Obtiene el identificador único de la cita.
     *
     * @return El ID de la cita.
     */
    public int getIdCita() {
        return idCita;
    }

    /**
     * Establece el identificador único de la cita.
     *
     * @param idCita El nuevo ID de la cita.
     */
    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    /**
     * Obtiene el estado actual de la cita.
     *
     * @return La cadena que describe el estado de la cita.
     */
    public String getEstadoCita() {
        return estadoCita;
    }

    /**
     * Establece el estado actual de la cita.
     *
     * @param estadoCita La nueva cadena de estado para la cita.
     */
    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

    /**
     * Obtiene la fecha y hora programada para la cita.
     *
     * @return El objeto {@link LocalDateTime} de la fecha y hora de la cita.
     */
    public LocalDateTime getFechaHoraCita() {
        return fechaHoraCita;
    }

    /**
     * Establece la fecha y hora programada para la cita.
     *
     * @param fechaHoraCita El nuevo objeto {@link LocalDateTime} de la fecha y hora.
     */
    public void setFechaHoraCita(LocalDateTime fechaHoraCita) {
        this.fechaHoraCita = fechaHoraCita;
    }

    /**
     * Obtiene la fecha y hora de solicitud original de la cita.
     *
     * @return El objeto {@link LocalDateTime} de la fecha de solicitud.
     */
    public LocalDateTime getFechaSolicitudCita() {
        return fechaSolicitudCita;
    }

    /**
     * Establece la fecha y hora de solicitud original de la cita.
     *
     * @param fechaSolicitudCita El nuevo objeto {@link LocalDateTime} de la fecha de solicitud.
     */
    public void setFechaSolicitudCita(LocalDateTime fechaSolicitudCita) {
        this.fechaSolicitudCita = fechaSolicitudCita;
    }

    /**
     * Obtiene las notas o comentarios adicionales de la cita.
     *
     * @return La cadena de texto con las notas.
     */
    public String getNotas() {
        return notas;
    }

    /**
     * Establece las notas o comentarios adicionales de la cita.
     *
     * @param notas La nueva cadena de texto para las notas.
     */
    public void setNotas(String notas) {
        this.notas = notas;
    }

    /**
     * Obtiene el identificador del cliente asociado a la cita.
     *
     * @return El ID del cliente.
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el identificador del cliente asociado a la cita.
     *
     * @param idCliente El nuevo ID del cliente.
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * Obtiene el identificador del estilista asignado a la cita.
     *
     * @return El ID del estilista.
     */
    public int getIdEstilista() {
        return idEstilista;
    }

    /**
     * Establece el identificador del estilista asignado a la cita.
     *
     * @param idEstilista El nuevo ID del estilista.
     */
    public void setIdEstilista(int idEstilista) {
        this.idEstilista = idEstilista;
    }

    /**
     * Obtiene la lista de identificadores de los servicios contratados para esta cita.
     *
     * @return Una {@link List} de {@link Integer} con los IDs de los servicios.
     */
    public List<Integer> getServicios() {
        return servicios;
    }

    /**
     * Establece la lista de identificadores de los servicios contratados para esta cita.
     *
     * @param servicios La nueva {@link List} de {@link Integer} con los IDs de los servicios.
     */
    public void setServicios(List<Integer> servicios) {
        this.servicios = servicios;
    }
}