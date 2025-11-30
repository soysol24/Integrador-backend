package org.pi.Services;

import org.pi.Models.Estilista;
import org.pi.Repositories.EstilistaRepository;
import org.pi.dto.EstilistaDTO;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Estilista}.
 * Implementa la validación de reglas de negocio específicas, como la imposibilidad de
 * eliminar un estilista con citas activas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EstilistaService {

    /** Repositorio utilizado para acceder a los datos de los estilistas en la base de datos. */
    private final EstilistaRepository estilistaRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Estilistas.
     *
     * @param estilistaRepository Instancia del {@link EstilistaRepository} a utilizar.
     */
    public EstilistaService(EstilistaRepository estilistaRepository) {
        this.estilistaRepository = estilistaRepository;
    }

    /**
     * Recupera una lista de todos los estilistas activos con sus datos detallados (incluyendo valoración promedio).
     *
     * @return Una {@link List} de objetos {@link EstilistaDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<EstilistaDTO> findAll() throws SQLException {
        return estilistaRepository.findAll();
    }

    /**
     * Busca un estilista por su identificador único, incluyendo sus horarios y valoración.
     *
     * @param id El ID del estilista a buscar.
     * @return El objeto {@link EstilistaDTO} detallado si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public EstilistaDTO findById(int id) throws SQLException {
        return estilistaRepository.findById(id);
    }

    /**
     * Crea y guarda un nuevo estilista en la base de datos (involucrando la creación del usuario y empleado base).
     *
     * @param estilista El objeto {@link Estilista} a guardar.
     * @return El objeto {@link Estilista} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Estilista create(Estilista estilista) throws SQLException {
        return estilistaRepository.save(estilista);
    }

    /**
     * Actualiza la información de un estilista existente.
     *
     * @param id El ID del estilista a actualizar.
     * @param estilista El objeto {@link Estilista} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Estilista estilista) throws SQLException {
        estilista.setIdEmpleado(id); // Asegura que el ID de Empleado esté configurado
        return estilistaRepository.update(estilista);
    }

    /**
     * Elimina permanentemente un estilista aplicando una regla de negocio.
     *
     * @param id El ID del estilista a eliminar.
     * @return {@code true} si la eliminación fue exitosa.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     * @throws IllegalStateException Si el estilista tiene citas pendientes o confirmadas.
     */
    public boolean delete(int id) throws SQLException, IllegalStateException {
        // Regla de negocio: No eliminar si tiene citas pendientes o confirmadas.
        if (estilistaRepository.hasCitas(id)) {
            throw new IllegalStateException("No se puede eliminar el estilista porque tiene citas activas.");
        }
        return estilistaRepository.delete(id);
    }

    /**
     * Recupera una lista de estilistas que pueden realizar un servicio específico.
     *
     * @param idServicio El ID del servicio a buscar.
     * @return Una {@link List} de objetos {@link EstilistaDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<EstilistaDTO> getEstilistasByServicio(int idServicio) throws SQLException {
        return estilistaRepository.findEstilistasByServicio(idServicio);
    }

    /**
     * Asigna un servicio como parte de las habilidades del estilista.
     *
     * @param idEstilista El ID del estilista.
     * @param idServicio El ID del servicio a asignar.
     * @return {@code true} si la asignación fue exitosa o si la relación ya existía.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean createServicio(int idEstilista, int idServicio) throws SQLException {
        return estilistaRepository.asignarServicio(idEstilista, idServicio);
    }

    /**
     * Asigna un bloque de horario de trabajo a un estilista.
     *
     * @param idEstilista El ID del estilista.
     * @param dia El día de la semana (e.g., "Lunes").
     * @param inicio La hora de inicio del bloque.
     * @param fin La hora de fin del bloque.
     * @return {@code true} si la asignación fue exitosa o si la relación ya existía.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean createHorario(int idEstilista, String dia, String inicio, String fin) throws SQLException {
        return estilistaRepository.asignarHorario(idEstilista, dia, inicio, fin);
    }
}