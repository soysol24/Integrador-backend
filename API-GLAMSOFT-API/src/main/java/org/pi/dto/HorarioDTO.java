package org.pi.dto;

import java.time.LocalTime;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información de un bloque de horario.
 * Esta estructura incluye el día, la hora de inicio y fin, y opcionalmente, el estilista
 * al que está asignado dicho horario.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class HorarioDTO {

    /** Identificador único del bloque de horario. */
    private int idHorario;

    /** Día de la semana al que aplica el horario (e.g., "Lunes"). */
    private String dia;

    /** Hora de inicio del bloque de horario. */
    private LocalTime horaInicio;

    /** Hora de finalización del bloque de horario. */
    private LocalTime horaFin;

    /** Información concisa del estilista asociado a este horario (puede ser nulo en consultas generales). */
    private EstilistaDTO estilista;

    /**
     * Constructor utilizado para la consulta de bloques de horario sin un ID de estilista.
     *
     * @param dia Día de la semana.
     * @param horaInicio Hora de inicio del horario.
     * @param horaFin Hora de finalización del horario.
     */
    public HorarioDTO(String dia, LocalTime horaInicio, LocalTime horaFin) {
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    /**
     * Constructor por defecto.
     */
    public HorarioDTO() {}

    // Getters y Setters

    /** Obtiene el ID del horario. */
    public int getIdHorario() { return idHorario; }

    /** Establece el ID del horario. */
    public void setIdHorario(int idHorario) { this.idHorario = idHorario; }

    /** Obtiene el día de la semana. */
    public String getDia() { return dia; }

    /** Establece el día de la semana. */
    public void setDia(String dia) { this.dia = dia; }

    /** Obtiene la hora de inicio. */
    public LocalTime getHoraInicio() { return horaInicio; }

    /** Establece la hora de inicio. */
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    /** Obtiene la hora de finalización. */
    public LocalTime getHoraFin() { return horaFin; }

    /** Establece la hora de finalización. */
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    /** Obtiene el DTO del estilista asociado. */
    public EstilistaDTO getEstilista() { return estilista; }

    /** Establece el DTO del estilista asociado. */
    public void setEstilista(EstilistaDTO estilista) { this.estilista = estilista; }

    /**
     * DTO anidado para transferir información esencial del estilista asociado al horario.
     */
    public static class EstilistaDTO {

        /** Identificador único del estilista. */
        private int idEstilista;

        /** Nombre del estilista. */
        private String nombre;

        /** Obtiene el ID del estilista. */
        public int getIdEstilista() { return idEstilista; }

        /** Establece el ID del estilista. */
        public void setIdEstilista(int idEstilista) { this.idEstilista = idEstilista; }

        /** Obtiene el nombre del estilista. */
        public String getNombre() { return nombre; }

        /** Establece el nombre del estilista. */
        public void setNombre(String nombre) { this.nombre = nombre; }
    }
}