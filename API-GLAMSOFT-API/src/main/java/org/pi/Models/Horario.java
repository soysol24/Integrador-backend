package org.pi.Models;
import java.time.LocalTime;

/**
 * Representa un fragmento de horario de trabajo o disponibilidad,
 * definido por una hora de inicio, una hora de fin y un día específico de la semana.
 * Esta clase es utilizada para gestionar la disponibilidad de los estilistas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Horario {

    /** Identificador único del registro de horario. */
    private int idHorario;

    /** Hora en que comienza el bloque de horario, utilizando el objeto {@link LocalTime}. */
    private LocalTime horaInicio;

    /** Hora en que finaliza el bloque de horario, utilizando el objeto {@link LocalTime}. */
    private LocalTime horaFin;

    /** El día de la semana al que aplica este horario (e.g., "Lunes", "Martes"). */
    private String diaSemana; // Nota: El comentario sugiere cambiar a 'int' en la base de datos.

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Horario con valores predeterminados.
     */
    public Horario() {
    }

    /**
     * Constructor utilizado para crear un nuevo registro de horario sin un ID asignado (típicamente antes de guardarse en la BD).
     *
     * @param horaInicio La hora de inicio del horario.
     * @param horaFin La hora de fin del horario.
     * @param diaSemana El día de la semana (e.g., "Miércoles").
     */
    public Horario(LocalTime horaInicio, LocalTime horaFin, String diaSemana) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.diaSemana = diaSemana;
    }

    /**
     * Constructor completo para inicializar todos los atributos de la clase Horario.
     *
     * @param idHorario Identificador único del registro de horario.
     * @param horaInicio La hora de inicio del horario.
     * @param horaFin La hora de fin del horario.
     * @param diaSemana El día de la semana.
     */
    public Horario(int idHorario, LocalTime horaInicio, LocalTime horaFin, String diaSemana) {
        this.idHorario = idHorario;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.diaSemana = diaSemana;
    }

    /**
     * Obtiene el identificador único del horario.
     *
     * @return El ID del horario.
     */
    public int getIdHorario() {
        return idHorario;
    }

    /**
     * Establece el identificador único del horario.
     *
     * @param idHorario El nuevo ID del horario.
     */
    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    /**
     * Obtiene la hora de inicio del bloque de horario.
     *
     * @return El objeto {@link LocalTime} de la hora de inicio.
     */
    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    /**
     * Establece la hora de inicio del bloque de horario.
     *
     * @param horaInicio El nuevo objeto {@link LocalTime} de la hora de inicio.
     */
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    /**
     * Obtiene la hora de finalización del bloque de horario.
     *
     * @return El objeto {@link LocalTime} de la hora de fin.
     */
    public LocalTime getHoraFin() {
        return horaFin;
    }

    /**
     * Establece la hora de finalización del bloque de horario.
     *
     * @param horaFin El nuevo objeto {@link LocalTime} de la hora de fin.
     */
    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    /**
     * Establece el día de la semana al que aplica este horario.
     *
     * @param diaSemana La cadena de texto del día de la semana.
     */
    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    /**
     * Obtiene el día de la semana al que aplica este horario.
     *
     * @return La cadena de texto del día de la semana.
     */
    public String getDiaSemana() {
        return diaSemana;
    }
}