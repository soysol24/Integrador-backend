package org.pi.Services;

import org.pi.Models.Servicio;
import org.pi.Repositories.ServicioRepository;
import org.pi.dto.ServicioDTO;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Servicio}.
 * Esta capa maneja el filtrado de servicios y la recuperación de datos detallados
 * (como valoración promedio) para la capa de presentación.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ServicioService {

    /** Repositorio utilizado para acceder a los datos de los servicios en la base de datos. */
    private final ServicioRepository servicioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Servicios.
     *
     * @param servicioRepository Instancia del {@link ServicioRepository} a utilizar.
     */
    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    /**
     * Recupera una lista de todos los servicios disponibles, permitiendo filtrar por categoría y estado de actividad.
     * Los resultados incluyen la categoría y, si es relevante, información de valoración.
     *
     * @param categoria Nombre de la categoría a filtrar (puede ser nulo).
     * @param activo Estado de actividad del servicio (puede ser nulo).
     * @return Una {@link List} de objetos {@link ServicioDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<ServicioDTO> findAll(String categoria, Boolean activo) throws SQLException {
        return servicioRepository.findAll(categoria, activo);
    }

    /**
     * Busca un servicio específico por su identificador único.
     * La consulta detallada incluye la valoración promedio y el total de valoraciones.
     *
     * @param id El ID del servicio a buscar.
     * @return El objeto {@link ServicioDTO} detallado si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public ServicioDTO findById(int id) throws SQLException {
        return servicioRepository.findById(id);
    }

    /**
     * Crea y guarda un nuevo servicio en la base de datos.
     *
     * @param servicio El objeto {@link Servicio} (Modelo) a guardar.
     * @return El objeto {@link Servicio} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Servicio create(Servicio servicio) throws SQLException {
        return servicioRepository.save(servicio);
    }

    /**
     * Actualiza la información completa de un servicio existente.
     *
     * @param id El ID del servicio a actualizar.
     * @param servicio El objeto {@link Servicio} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Servicio servicio) throws SQLException {
        servicio.setIdServicio(id); // Asegura que el ID esté configurado para la actualización
        return servicioRepository.update(servicio);
    }

    /**
     * Desactiva (soft delete) un servicio existente.
     *
     * @param id El ID del servicio a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return servicioRepository.softDelete(id);
    }
}