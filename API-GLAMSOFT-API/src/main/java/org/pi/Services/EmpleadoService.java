package org.pi.Services;

import org.pi.Models.Empleado;
import org.pi.Repositories.EmpleadoRepository;
import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Empleado}.
 * Esta capa coordina la interacción entre los controladores y el {@link EmpleadoRepository},
 * manejando los Modelos directamente.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EmpleadoService {

    /** Repositorio utilizado para acceder a los datos de los empleados en la base de datos. */
    private final EmpleadoRepository empleadoRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Empleados.
     *
     * @param empleadoRepository Instancia del {@link EmpleadoRepository} a utilizar.
     */
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    /**
     * Recupera una lista de todos los empleados del sistema.
     *
     * @return Una {@link List} de objetos {@link Empleado}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<Empleado> getAll() throws SQLException {
        return empleadoRepository.findAll();
    }

    /**
     * Busca un empleado por su identificador único.
     *
     * @param id El ID del empleado a buscar.
     * @return El objeto {@link Empleado} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Empleado getById(int id) throws SQLException {
        return empleadoRepository.findById(id);
    }

    /**
     * Busca un empleado por su identificador único (alias de {@link #getById(int)}).
     *
     * @param id El ID del empleado a buscar.
     * @return El objeto {@link Empleado} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Empleado findById(int id) throws SQLException {
        return empleadoRepository.findById(id);
    }

    /**
     * Recupera una lista de empleados que pertenecen a un rol de usuario específico.
     *
     * @param idRol El ID del rol de usuario a buscar (e.g., rol Estilista).
     * @return Una {@link List} de objetos {@link Empleado} con el rol especificado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<Empleado> getByRol(int idRol) throws SQLException {
        return empleadoRepository.findByRol(idRol);
    }

    /**
     * Crea y guarda un nuevo empleado en la base de datos.
     *
     * @param empleado El objeto {@link Empleado} a guardar.
     * @return El objeto {@link Empleado} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Empleado create(Empleado empleado) throws SQLException {
        // Nota: La creación del usuario base se manejaría fuera de este servicio
        // o en un servicio de autenticación que coordine UsuarioRepository y EmpleadoRepository.
        return empleadoRepository.save(empleado);
    }

    /**
     * Actualiza la información de un empleado existente (datos propios de la tabla empleado).
     *
     * @param empleado El objeto {@link Empleado} con los nuevos datos y el ID.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(Empleado empleado) throws SQLException {
        // Se asume que los datos del usuario base (email, password) se actualizan por separado.
        return empleadoRepository.update(empleado);
    }

    /**
     * Elimina permanentemente un registro de empleado por su ID.
     *
     * @param id El ID del empleado a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return empleadoRepository.delete(id);
    }
}