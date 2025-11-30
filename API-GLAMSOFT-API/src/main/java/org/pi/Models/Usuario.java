package org.pi.Models;

/**
 * Clase base que representa a cualquier usuario del sistema, ya sea Cliente o Empleado.
 * Contiene los atributos comunes de autenticación e identidad necesarios para el acceso.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Usuario {

    /** Identificador único del usuario. Es la clave primaria en la base de datos. */
    private int idUsuario;

    /** Nombre completo del usuario. */
    private String nombre;

    /** Correo electrónico único del usuario, utilizado generalmente para login. */
    private String email;

    /** Número de teléfono de contacto del usuario. */
    private String telefono;

    /** Contraseña del usuario (idealmente almacenada como un hash seguro). */
    private String password;

    /** Identificador del rol asociado al usuario (e.g., 1=Admin, 2=Estilista, 3=Cliente). */
    private int idRol;

    /** Indica si la cuenta del usuario está activa (true) o inactiva (false). Por defecto, es true. */
    private boolean activo = true;

    // Constructores

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Usuario con valores predeterminados (activo = true).
     */
    public Usuario() {}

    /**
     * Constructor completo para inicializar todos los atributos de un Usuario.
     *
     * @param idUsuario Identificador único del usuario.
     * @param nombre Nombre completo del usuario.
     * @param email Correo electrónico único.
     * @param telefono Número de teléfono de contacto.
     * @param password Contraseña del usuario.
     * @param idRol ID del rol de acceso.
     * @param activo Estado de actividad de la cuenta.
     */
    public Usuario(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
        this.idRol = idRol;
        this.activo = activo;
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único del usuario.
     *
     * @return El ID del usuario.
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el identificador único del usuario.
     *
     * @param idUsuario El nuevo ID del usuario.
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el nombre completo del usuario.
     *
     * @return El nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre completo del usuario.
     *
     * @param nombre El nuevo nombre del usuario.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return El email del usuario.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electrónico del usuario.
     *
     * @param email El nuevo email del usuario.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene el número de teléfono del usuario.
     *
     * @return El número de teléfono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el número de teléfono del usuario.
     *
     * @param telefono El nuevo número de teléfono.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene la contraseña del usuario.
     *
     * @return La contraseña (sin hashear) o el hash de la contraseña.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Establece la contraseña del usuario.
     *
     * @param password La nueva contraseña o hash de la contraseña.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Obtiene el identificador del rol asociado al usuario.
     *
     * @return El ID del rol.
     */
    public int getIdRol() {
        return idRol;
    }

    /**
     * Establece el identificador del rol asociado al usuario.
     *
     * @param idRol El nuevo ID del rol.
     */
    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    /**
     * Indica si el usuario está activo.
     *
     * @return {@code true} si el usuario está activo, {@code false} en caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado de actividad del usuario.
     *
     * @param activo El nuevo estado de actividad.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}