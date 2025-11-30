package org.pi.dto;

import java.sql.Timestamp;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información esencial y no sensible
 * de un empleado (incluyendo estilistas) desde las capas internas a la capa de presentación.
 * Combina datos de las tablas base (empleado y usuario) en una única estructura de respuesta.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EmpleadoDTO {

    /** Identificador único del empleado. */
    private int idEmpleado;

    /** Nombre completo del empleado. */
    private String nombre;

    /** Puesto o rol principal que desempeña el empleado. */
    private String puesto;

    /** Número de teléfono de contacto. */
    private String telefono;

    /** Correo electrónico del empleado. */
    private String email;

    /** Fecha de contratación o registro del empleado. */
    private Timestamp fechaContratacion;

    /** Estado de actividad del empleado. */
    private boolean activo;

    // Getters y Setters

    /** Obtiene el ID del empleado. */
    public int getIdEmpleado() { return idEmpleado; }

    /** Establece el ID del empleado. */
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }

    /** Obtiene el nombre completo. */
    public String getNombre() { return nombre; }

    /** Establece el nombre completo. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Obtiene el puesto. */
    public String getPuesto() { return puesto; }

    /** Establece el puesto. */
    public void setPuesto(String puesto) { this.puesto = puesto; }

    /** Obtiene el teléfono. */
    public String getTelefono() { return telefono; }

    /** Establece el teléfono. */
    public void setTelefono(String telefono) { this.telefono = telefono; }

    /** Obtiene el correo electrónico. */
    public String getEmail() { return email; }

    /** Establece el correo electrónico. */
    public void setEmail(String email) { this.email = email; }

    /** Obtiene la fecha de contratación. */
    public Timestamp getFechaContratacion() { return fechaContratacion; }

    /** Establece la fecha de contratación. */
    public void setFechaContratacion(Timestamp fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    /** Indica si el empleado está activo. */
    public boolean isActivo() { return activo; }

    /** Establece el estado de actividad. */
    public void setActivo(boolean activo) { this.activo = activo; }
}