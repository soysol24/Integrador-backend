package org.pi.Services;

import org.pi.Models.Formulario;
import org.pi.Repositories.FormularioRepository;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Formulario}.
 * Actúa como intermediario directo con el repositorio para la gestión de plantillas de formularios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class FormularioService {

    /** Repositorio utilizado para acceder a los datos de los formularios en la base de datos. */
    private final FormularioRepository formularioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Formularios.
     *
     * @param formularioRepository Instancia del {@link FormularioRepository} a utilizar.
     */
    public FormularioService(FormularioRepository formularioRepository) {
        this.formularioRepository = formularioRepository;
    }

    /**
     * Recupera una lista de todos los formularios activos del sistema.
     *
     * @return Una {@link List} de objetos {@link Formulario}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<Formulario> findAll() throws SQLException {
        return formularioRepository.findAll();
    }

    /**
     * Busca un formulario específico por su identificador único.
     *
     * @param id El ID del formulario a buscar.
     * @return El objeto {@link Formulario} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Formulario findById(int id) throws SQLException {
        return formularioRepository.findById(id);
    }

    /**
     * Crea y guarda un nuevo formulario en la base de datos.
     *
     * @param formulario El objeto {@link Formulario} (Modelo) a guardar.
     * @return El objeto {@link Formulario} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Formulario create(Formulario formulario) throws SQLException {
        return formularioRepository.save(formulario);
    }

    /**
     * Actualiza la información de un formulario existente.
     *
     * @param id El ID del formulario a actualizar.
     * @param formulario El objeto {@link Formulario} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Formulario formulario) throws SQLException {
        formulario.setIdFormulario(id); // Asegura que el ID esté configurado para la actualización
        return formularioRepository.update(formulario);
    }

    /**
     * Desactiva (soft delete) un formulario existente.
     *
     * @param id El ID del formulario a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return formularioRepository.softDelete(id);
    }
}