package org.pi.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) utilizado para consolidar y transferir la información completa
 * de una cita desde la capa de persistencia (Repository) a la capa de presentación (Controller).
 * Esta estructura incluye detalles de la cita, del cliente, del estilista y de los servicios asociados.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CitaDTO {
    // Campos principales de la cita

    /** Identificador único de la cita. */
    private int idCita;

    /** Fecha y hora programada para la cita. */
    private LocalDateTime fechaHoraCita;

    /** Fecha y hora en que la cita fue solicitada. */
    private LocalDateTime fechaSolicitud;

    /** Fecha y hora en que la cita fue completada o finalizada. */
    private LocalDateTime fechaFinalizacion;

    /** Estado actual de la cita (e.g., "PENDIENTE", "APROBADA", "COMPLETADA"). */
    private String estadoCita;

    /** Notas o comentarios adicionales. */
    private String notas;

    /** Precio total acumulado de todos los servicios de la cita. */
    private double precioTotal;

    // Datos del Cliente

    /** ID del cliente asociado a la cita. */
    private int idCliente;

    /** Nombre completo del cliente. */
    private String nombreCliente;

    /** Número de teléfono del cliente. */
    private String telefonoCliente;

    // Datos del Estilista

    /** ID del estilista asignado a la cita. */
    private int idEstilista;

    /** Nombre completo del estilista. */
    private String nombreEstilista;

    /** Puesto o especialidad del estilista. */
    private String especialidadEstilista;

    // Lista de Servicios

    /** Lista de los servicios asociados a esta cita. */
    private List<ServicioDTO> servicios = new ArrayList<>();

    // Getters y Setters

    /** Obtiene el ID de la cita. */
    public int getIdCita() { return idCita; }

    /** Establece el ID de la cita. */
    public void setIdCita(int idCita) { this.idCita = idCita; }

    /** Obtiene la fecha y hora de la cita. */
    public LocalDateTime getFechaHoraCita() { return fechaHoraCita; }

    /** Establece la fecha y hora de la cita. */
    public void setFechaHoraCita(LocalDateTime fechaHoraCita) { this.fechaHoraCita = fechaHoraCita; }

    /** Obtiene la fecha de solicitud. */
    public LocalDateTime getFechaSolicitud() { return fechaSolicitud; }

    /** Establece la fecha de solicitud. */
    public void setFechaSolicitud(LocalDateTime fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    /** Obtiene la fecha de finalización. */
    public LocalDateTime getFechaFinalizacion() { return fechaFinalizacion; }

    /** Establece la fecha de finalización. */
    public void setFechaFinalizacion(LocalDateTime fechaFinalizacion) { this.fechaFinalizacion = fechaFinalizacion; }

    /** Obtiene el estado de la cita. */
    public String getEstadoCita() { return estadoCita; }

    /** Establece el estado de la cita. */
    public void setEstadoCita(String estadoCita) { this.estadoCita = estadoCita; }

    /** Obtiene las notas de la cita. */
    public String getNotas() { return notas; }

    /** Establece las notas de la cita. */
    public void setNotas(String notas) { this.notas = notas; }

    /** Obtiene el precio total de la cita. */
    public double getPrecioTotal() { return precioTotal; }

    /** Establece el precio total de la cita. */
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }

    /** Obtiene el ID del cliente. */
    public int getIdCliente() { return idCliente; }

    /** Establece el ID del cliente. */
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    /** Obtiene el nombre del cliente. */
    public String getNombreCliente() { return nombreCliente; }

    /** Establece el nombre del cliente. */
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    /** Obtiene el teléfono del cliente. */
    public String getTelefonoCliente() { return telefonoCliente; }

    /** Establece el teléfono del cliente. */
    public void setTelefonoCliente(String telefonoCliente) { this.telefonoCliente = telefonoCliente; }

    /** Obtiene el ID del estilista. */
    public int getIdEstilista() { return idEstilista; }

    /** Establece el ID del estilista. */
    public void setIdEstilista(int idEstilista) { this.idEstilista = idEstilista; }

    /** Obtiene el nombre del estilista. */
    public String getNombreEstilista() { return nombreEstilista; }

    /** Establece el nombre del estilista. */
    public void setNombreEstilista(String nombreEstilista) { this.nombreEstilista = nombreEstilista; }

    /** Obtiene la especialidad del estilista. */
    public String getEspecialidadEstilista() { return especialidadEstilista; }

    /** Establece la especialidad del estilista. */
    public void setEspecialidadEstilista(String especialidadEstilista) { this.especialidadEstilista = especialidadEstilista; }

    /** Obtiene la lista de servicios. */
    public List<ServicioDTO> getServicios() { return servicios; }

    /** Establece la lista de servicios. */
    public void setServicios(List<ServicioDTO> servicios) { this.servicios = servicios; }

    /**
     * Agrega un servicio a la cita y actualiza automáticamente el precio total.
     * Este método es utilizado durante el mapeo de resultados de consulta complejos.
     *
     * @param id ID del servicio.
     * @param nombre Nombre del servicio.
     * @param precio Precio del servicio.
     * @param duracion Duración del servicio.
     */
    public void addServicio(int id, String nombre, double precio, int duracion) {
        this.servicios.add(new ServicioDTO(id, nombre, precio, duracion));
        this.precioTotal += precio; // Auto-calcular precio total
    }

    /**
     * DTO anidado para representar la información básica de un servicio asociado a la cita.
     */
    public static class ServicioDTO {

        /** Identificador único del servicio. */
        private int idServicio;

        /** Nombre del servicio. */
        private String nombre;

        /** Precio aplicado al servicio en esta cita. */
        private double precio;

        /** Duración en minutos del servicio. */
        private int duracion;

        /**
         * Constructor para la clase anidada ServicioDTO.
         */
        public ServicioDTO(int idServicio, String nombre, double precio, int duracion) {
            this.idServicio = idServicio;
            this.nombre = nombre;
            this.precio = precio;
            this.duracion = duracion;
        }

        /** Obtiene el ID del servicio. */
        public int getIdServicio() { return idServicio; }

        /** Obtiene el nombre. */
        public String getNombre() { return nombre; }

        /** Obtiene el precio. */
        public double getPrecio() { return precio; }

        /** Obtiene la duración. */
        public int getDuracion() { return duracion; }
    }
}