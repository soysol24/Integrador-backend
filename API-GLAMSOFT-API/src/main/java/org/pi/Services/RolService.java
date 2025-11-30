package org.pi.Services;

import org.pi.Models.Rol;
import org.pi.Repositories.RolRepository;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Rol}.
 * Esta capa actúa como intermediario entre los controladores y el repositorio,
 * manejando la gestión y administración de los roles de usuario.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RolService {

    /** Repositorio utilizado para acceder a los datos de los roles en la base de datos. */
    private final RolRepository rolRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Roles.
     *
     * @param rolRepository Instancia del {@link RolRepository} a utilizar.
     */
    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    /**
     * Recupera una lista de todos los roles activos del sistema.
     *
     * @return Una {@link List} de objetos {@link Rol}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<Rol> findAll() throws SQLException {
        return rolRepository.findAll();
    }

    /**
     * Busca un rol específico por su identificador único.
     *
     * @param id El ID del rol a buscar.
     * @return El objeto {@link Rol} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Rol findById(int id) throws SQLException {
        return rolRepository.findById(id);
    }

    /**
     * Crea y guarda un nuevo rol en la base de datos.
     *
     * @param rol El objeto {@link Rol} (Modelo) a guardar.
     * @return El objeto {@link Rol} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Rol create(Rol rol) throws SQLException {
        return rolRepository.save(rol);
    }

    /**
     * Actualiza la información de un rol existente.
     *
     * @param id El ID del rol a actualizar.
     * @param rol El objeto {@link Rol} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Rol rol) throws SQLException {
        rol.setIdRol(id); // Asegura que el ID esté configurado para la actualización
        return rolRepository.update(rol);
    }

    /**
     * Desactiva (soft delete) un rol existente.
     *
     * @param id El ID del rol a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return rolRepository.softDelete(id);
    }
}