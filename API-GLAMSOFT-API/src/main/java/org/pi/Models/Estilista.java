package org.pi.Models;

/**
 * Representa a un estilista del sistema.
 * Esta clase extiende la funcionalidad de {@link Empleado} para añadir
 * la referencia a su horario de trabajo específico.
 * Hereda todas las propiedades de {@link Empleado} y {@link Usuario}.
 *
 * @author [Mariana Alvarado]
 * @version 1.0
 */
public class Estilista extends Empleado {

    /** Identificador único del horario de trabajo asignado a este estilista. */
    private int idHorario;

    /**
     * Constructor por defecto.
     * Inicializa un objeto Estilista llamando al constructor por defecto de la clase base {@link Empleado}.
     */
    public Estilista() {
        super();
    }

    /**
     * Constructor completo para inicializar un objeto Estilista con todos sus atributos,
     * incluyendo los heredados de {@link Empleado} y {@link Usuario}.
     *
     * @param idUsuario Identificador único del usuario (heredado de Usuario).
     * @param nombre Nombre completo del usuario (heredado de Usuario).
     * @param email Correo electrónico del usuario (heredado de Usuario).
     * @param telefono Número de teléfono del usuario (heredado de Usuario).
     * @param password Contraseña o hash de la contraseña (heredado de Usuario).
     * @param idRol ID del rol asociado al usuario (heredado de Usuario).
     * @param activo Estado de actividad del usuario (heredado de Usuario).
     * @param idEmpleado Identificador único específico del empleado (heredado de Empleado).
     * @param puesto El puesto o rol que desempeña el empleado (heredado de Empleado).
     * @param imagenPerfil URL o ruta a la imagen de perfil del empleado (heredado de Empleado).
     * @param idHorario Identificador único del horario de trabajo asignado al estilista.
     */
    public Estilista(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo, int idEmpleado, String puesto, String imagenPerfil, int idHorario) {
        super(idUsuario, nombre, email, telefono, password, idRol, activo, idEmpleado, puesto, imagenPerfil);
        this.idHorario = idHorario;
    }

    /**
     * Obtiene el identificador del horario de trabajo asignado a este estilista.
     *
     * @return El ID del horario.
     */
    public int getIdHorario() {
        return idHorario;
    }

    /**
     * Establece el identificador del horario de trabajo asignado a este estilista.
     *
     * @param idHorario El nuevo ID del horario.
     */
    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }
}