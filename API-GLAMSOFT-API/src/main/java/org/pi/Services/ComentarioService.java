package org.pi.Services;

import org.pi.Models.Comentario;
import org.pi.Repositories.ComentarioRepository;
import org.pi.dto.ComentarioDTO;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Comentario}.
 * Actúa como intermediario entre la capa de presentación y el repositorio, manejando
 * la recuperación y persistencia de comentarios en formato DTO para las lecturas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ComentarioService {

    /** Repositorio utilizado para acceder a los datos de los comentarios en la base de datos. */
    private final ComentarioRepository comentarioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Comentarios.
     *
     * @param comentarioRepository Instancia del {@link ComentarioRepository} a utilizar.
     */
    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

    /**
     * Recupera todos los comentarios activos del sistema en formato DTO.
     *
     * @return Una {@link List} de objetos {@link ComentarioDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<ComentarioDTO> findAll() throws SQLException {
        return comentarioRepository.findAll();
    }

    /**
     * Busca un comentario específico por su identificador único.
     *
     * @param id El ID del comentario a buscar.
     * @return El objeto {@link ComentarioDTO} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public ComentarioDTO findById(int id) throws SQLException {
        return comentarioRepository.findById(id);
    }


    /**
     * Recupera todos los comentarios asociados a un cliente específico.
     *
     * @param idCliente El ID del cliente cuyos comentarios se desean buscar.
     * @return Una {@link List} de objetos {@link ComentarioDTO} del cliente.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<ComentarioDTO> findByCliente(int idCliente) throws SQLException {
        return comentarioRepository.findByCliente(idCliente);
    }

    /**
     * Crea y guarda un nuevo comentario en la base de datos.
     *
     * @param comentario El objeto {@link Comentario} (Modelo) a guardar.
     * @return El objeto {@link Comentario} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Comentario create(Comentario comentario) throws SQLException {
        // Podría incluir lógica de validación previa (e.g., verificar que idCita exista)
        return comentarioRepository.save(comentario);
    }

    /**
     * Actualiza el contenido de un comentario existente.
     *
     * @param id El ID del comentario a actualizar.
     * @param comentario El objeto {@link Comentario} con el nuevo contenido.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Comentario comentario) throws SQLException {
        comentario.setIdComentario(id); // Asegura que el ID esté configurado para la actualización
        return comentarioRepository.update(comentario);
    }

    /**
     * Desactiva (soft delete) un comentario existente.
     *
     * @param id El ID del comentario a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return comentarioRepository.softDelete(id);
    }
}