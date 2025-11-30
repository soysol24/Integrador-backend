package org.pi.Services;

import org.pi.Models.Horario;
import org.pi.Repositories.HorarioRepository;
import org.pi.dto.HorarioDTO;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Horario}.
 * Esta capa aplica validaciones básicas y coordina la persistencia de los bloques de horario
 * y su vinculación con los estilistas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class HorarioService {

    /** Repositorio utilizado para acceder a los datos de los horarios en la base de datos. */
    private final HorarioRepository horarioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Horarios.
     *
     * @param horarioRepository Instancia del {@link HorarioRepository} a utilizar.
     */
    public HorarioService(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

    /**
     * Recupera una lista de todos los bloques de horario activos, incluyendo el estilista asociado (si lo hay), en formato DTO.
     *
     * @return Una {@link List} de objetos {@link HorarioDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<HorarioDTO> findAll() throws SQLException {
        return horarioRepository.findAll();
    }

    /**
     * Busca un bloque de horario específico por su identificador único.
     *
     * @param id El ID del horario a buscar.
     * @return El objeto {@link HorarioDTO} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public HorarioDTO findById(int id) throws SQLException {
        return horarioRepository.findById(id);
    }

    /**
     * Crea un nuevo bloque de horario y lo asocia con un estilista específico.
     * Aplica la regla de negocio de que el ID del estilista debe ser válido.
     *
     * @param horario El objeto {@link Horario} (Modelo) a guardar.
     * @param idEstilista El ID del estilista al que se asignará el horario.
     * @return El objeto {@link Horario} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     * @throws IllegalArgumentException Si el ID del estilista no es válido.
     */
    public Horario create(Horario horario, int idEstilista) throws SQLException, IllegalArgumentException {
        // Validación de negocio
        if (idEstilista <= 0) {
            throw new IllegalArgumentException("Se requiere un ID de estilista válido.");
        }
        return horarioRepository.save(horario, idEstilista);
    }

    /**
     * Actualiza la información de un bloque de horario existente.
     *
     * @param id El ID del horario a actualizar.
     * @param horario El objeto {@link Horario} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Horario horario) throws SQLException {
        horario.setIdHorario(id); // Asegura que el ID esté configurado para la actualización
        return horarioRepository.update(horario);
    }

    /**
     * Desactiva (soft delete) un bloque de horario existente.
     *
     * @param id El ID del horario a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return horarioRepository.softDelete(id);
    }
}