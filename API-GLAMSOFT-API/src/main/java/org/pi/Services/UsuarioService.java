package org.pi.Services;

import org.pi.Models.Usuario;
import org.pi.Repositories.UsuarioRepository;

import java.sql.SQLException;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad base {@link Usuario}.
 * Esta capa centraliza la búsqueda de usuarios por diferentes criterios (ID, email, teléfono)
 * y la gestión de la persistencia y desactivación (soft delete).
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class UsuarioService {

    /** Repositorio utilizado para acceder a los datos de los usuarios en la base de datos. */
    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Usuarios.
     *
     * @param usuarioRepository Instancia del {@link UsuarioRepository} a utilizar.
     */
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Busca un usuario por su identificador único.
     *
     * @param id El ID del usuario a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Usuario findUserById(int id) throws SQLException {
        return usuarioRepository.findUserById(id);
    }

    /**
     * Busca un usuario por su dirección de correo electrónico.
     *
     * @param email El correo electrónico a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Usuario findUserByEmail(String email) throws SQLException {
        return usuarioRepository.findUserByEmail(email);
    }

    /**
     * Busca un usuario por su número de teléfono.
     *
     * @param telefono El número de teléfono a buscar.
     * @return El objeto {@link Usuario} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Usuario findUserByTelefono(String telefono) throws SQLException {
        return usuarioRepository.findUserByTelefono(telefono);
    }

    /**
     * Guarda un nuevo usuario en la base de datos.
     *
     * @param usuario El objeto {@link Usuario} (Modelo) a guardar.
     * @return El objeto {@link Usuario} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Usuario saveUser(Usuario usuario) throws SQLException {
        // Nota: La lógica de negocio como el hashing de contraseñas debería ir aquí antes de llamar al repositorio.
        return usuarioRepository.saveUser(usuario);
    }

    /**
     * Actualiza la información de un usuario existente.
     *
     * @param usuario El objeto {@link Usuario} con los nuevos datos, incluyendo su ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean updateUser(Usuario usuario) throws SQLException {
        return usuarioRepository.updateUser(usuario);
    }

    /**
     * Desactiva (soft delete) un usuario existente, marcándolo como inactivo.
     *
     * @param id El ID del usuario a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean deleteUser(int id) throws SQLException {
        return usuarioRepository.softDeleteUser(id);
    }
}