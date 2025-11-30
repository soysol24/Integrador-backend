package org.pi.dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información completa y detallada
 * de un estilista desde las capas internas a la capa de presentación.
 * Esta estructura incluye datos de contacto, especialidad, estadísticas de valoración
 * y sus horarios de trabajo.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EstilistaDTO {

    /** Identificador único del estilista (ID del empleado). */
    private int idEstilista;

    /** Nombre completo del estilista (obtenido de la tabla usuario/empleado). */
    private String nombre;

    /** Puesto o especialidad principal del estilista. */
    private String especialidad;

    /** Número de teléfono de contacto. */
    private String telefono;

    /** Correo electrónico del estilista. */
    private String email;

    /** Indica si el estilista está activo en el sistema. */
    private boolean activo;

    /** Puntuación promedio de las valoraciones recibidas. */
    private double valoracionPromedio;

    /** Número total de valoraciones que ha recibido. */
    private int totalValoraciones;

    /** Lista de los bloques de horario de trabajo asignados al estilista. */
    private List<HorarioDTO> horarios;

    // Getters y Setters

    /** Obtiene el ID del estilista. */
    public int getIdEstilista() { return idEstilista; }

    /** Establece el ID del estilista. */
    public void setIdEstilista(int idEstilista) { this.idEstilista = idEstilista; }

    /** Obtiene el nombre completo. */
    public String getNombre() { return nombre; }

    /** Establece el nombre completo. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Obtiene la especialidad/puesto. */
    public String getEspecialidad() { return especialidad; }

    /** Establece la especialidad/puesto. */
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    /** Obtiene el teléfono. */
    public String getTelefono() { return telefono; }

    /** Establece el teléfono. */
    public void setTelefono(String telefono) { this.telefono = telefono; }

    /** Obtiene el correo electrónico. */
    public String getEmail() { return email; }

    /** Establece el correo electrónico. */
    public void setEmail(String email) { this.email = email; }

    /** Indica si el estilista está activo. */
    public boolean isActivo() { return activo; }

    /** Establece el estado de actividad. */
    public void setActivo(boolean activo) { this.activo = activo; }

    /** Obtiene la valoración promedio. */
    public double getValoracionPromedio() { return valoracionPromedio; }

    /** Establece la valoración promedio. */
    public void setValoracionPromedio(double valoracionPromedio) { this.valoracionPromedio = valoracionPromedio; }

    /** Obtiene el total de valoraciones. */
    public int getTotalValoraciones() { return totalValoraciones; }

    /** Establece el total de valoraciones. */
    public void setTotalValoraciones(int totalValoraciones) { this.totalValoraciones = totalValoraciones; }

    /** Obtiene la lista de horarios. */
    public List<HorarioDTO> getHorarios() { return horarios; }

    /** Establece la lista de horarios. */
    public void setHorarios(List<HorarioDTO> horarios) { this.horarios = horarios; }
}