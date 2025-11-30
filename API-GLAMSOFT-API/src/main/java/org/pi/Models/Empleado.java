package org.pi.Models;

/**
 * Representa a un empleado del sistema.
 * Esta clase extiende la funcionalidad de {@link Usuario} para incluir
 * atributos específicos de un rol de empleado, como su puesto y la información
 * de su perfil laboral.
 * * @author [Mariana Alvarado]
 * @version 1.0
 */
public class Empleado extends Usuario {

    /** Identificador único del empleado, independiente del ID de usuario. */
    private int idEmpleado;

    /** El puesto o rol que desempeña el empleado dentro de la organización (e.g., "Gerente", "Cajero"). */
    private String puesto;

    /** URL o ruta a la imagen de perfil del empleado. */
    private String imagenPerfil;

    // Los campos nombre, telefono, email, etc., se heredan de Usuario.

    /**
     * Constructor por defecto.
     * Inicializa un objeto Empleado llamando al constructor por defecto de la clase base {@link Usuario}.
     */
    public Empleado() {
        super();
    }

    /**
     * Constructor completo para inicializar un objeto Empleado con todos sus atributos,
     * incluyendo los heredados de la clase {@link Usuario}.
     *
     * @param idUsuario Identificador único del usuario (heredado).
     * @param nombre Nombre completo del usuario (heredado).
     * @param email Correo electrónico del usuario (heredado).
     * @param telefono Número de teléfono del usuario (heredado).
     * @param password Contraseña o hash de la contraseña (heredado).
     * @param idRol ID del rol asociado al usuario (heredado).
     * @param activo Estado de actividad del usuario (true si está activo) (heredado).
     * @param idEmpleado Identificador único específico del empleado.
     * @param puesto El puesto o rol que desempeña el empleado.
     * @param imagenPerfil URL o ruta a la imagen de perfil del empleado.
     */
    public Empleado(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo, int idEmpleado, String puesto, String imagenPerfil) {
        super(idUsuario, nombre, email, telefono, password, idRol, activo);
        this.idEmpleado = idEmpleado;
        this.puesto = puesto;
        this.imagenPerfil = imagenPerfil;
    }

    // Getters y Setters para los campos específicos de Empleado

    /**
     * Obtiene el identificador único de este empleado.
     *
     * @return El ID del empleado.
     */
    public int getIdEmpleado() {
        return idEmpleado;
    }

    /**
     * Establece el identificador único de este empleado.
     *
     * @param idEmpleado El nuevo ID del empleado.
     */
    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    /**
     * Obtiene el puesto que desempeña el empleado.
     *
     * @return La cadena de texto que representa el puesto (e.g., "Analista").
     */
    public String getPuesto() {
        return puesto;
    }

    /**
     * Establece el puesto que desempeña el empleado.
     *
     * @param puesto La nueva cadena de texto del puesto.
     */
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    /**
     * Obtiene la URL o ruta a la imagen de perfil del empleado.
     *
     * @return La cadena de texto de la ruta de la imagen de perfil.
     */
    public String getImagenPerfil() {
        return imagenPerfil;
    }

    /**
     * Establece la URL o ruta a la imagen de perfil del empleado.
     *
     * @param imagenPerfil La nueva cadena de texto de la ruta de la imagen.
     */
    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }
}