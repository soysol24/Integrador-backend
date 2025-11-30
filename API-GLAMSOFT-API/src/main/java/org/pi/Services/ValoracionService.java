package org.pi.Services;

import org.pi.Models.Valoracion;
import org.pi.Repositories.ValoracionRepository;
import org.pi.dto.ValoracionDTO;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Valoracion}.
 * Esta capa aplica reglas de negocio críticas, como asegurar que solo se puedan valorar
 * citas que hayan sido marcadas como 'COMPLETADAS' y validar el rango de la puntuación.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
// Nota: Se utiliza la sintaxis de Record de Java, la documentación se aplica al constructor principal.
public record ValoracionService(ValoracionRepository valoracionRepository) {

    /**
     * Recupera todas las valoraciones del sistema en formato DTO.
     *
     * @return Una {@link List} de objetos {@link ValoracionDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<ValoracionDTO> findAll() throws SQLException {
        return valoracionRepository.findAll();
    }

    /**
     * Busca una valoración específica por su identificador único.
     *
     * @param id El ID de la valoración a buscar.
     * @return El objeto {@link ValoracionDTO} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public ValoracionDTO findById(int id) throws SQLException {
        return valoracionRepository.findById(id);
    }

    /**
     * Crea y guarda una nueva valoración, aplicando reglas de negocio estrictas.
     * 1. Verifica que la {@link org.pi.Models.Cita} asociada esté en estado 'COMPLETADA'.
     * 2. Valida que la puntuación esté dentro del rango permitido (1.0 a 5.0).
     *
     * @param valoracion El objeto {@link Valoracion} (Modelo) a guardar.
     * @return El objeto {@link Valoracion} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     * @throws IllegalStateException Si la cita aún no ha sido completada.
     * @throws IllegalArgumentException Si la puntuación no está en el rango válido.
     */
    public Valoracion create(Valoracion valoracion) throws SQLException, IllegalStateException {
        // Regla de negocio: La cita debe estar completada
        if (!valoracionRepository.isCitaCompletada(valoracion.getIdCita())) {
            throw new IllegalStateException("Solo se pueden valorar citas completadas.");
        }

        // Validación de la puntuación (1.0 a 5.0)
        BigDecimal min = BigDecimal.ONE;
        BigDecimal max = new BigDecimal("5");
        if (valoracion.getPuntuacion().compareTo(min) < 0 || valoracion.getPuntuacion().compareTo(max) > 0) {
            throw new IllegalArgumentException("La calificación debe estar entre 1.0 y 5.0");
        }

        return valoracionRepository.save(valoracion);
    }

    /**
     * Actualiza la puntuación y el comentario de una valoración existente.
     *
     * @param id El ID de la valoración a actualizar.
     * @param valoracion El objeto {@link Valoracion} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Valoracion valoracion) throws SQLException {
        // Nota: Se podría añadir validación de rango de puntuación aquí también.
        valoracion.setIdValoracion(id);
        return valoracionRepository.update(valoracion);
    }

    /**
     * Elimina permanentemente una valoración por su ID.
     *
     * @param id El ID de la valoración a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return valoracionRepository.delete(id);
    }
}