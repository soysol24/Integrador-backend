package org.pi.Services;

import org.pi.Models.Categoria;
import org.pi.Models.Servicio;
import org.pi.Repositories.CategoriaRepository;
import org.pi.dto.CategoriaDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones relacionadas con las {@link Categoria}s.
 * Actúa como intermediario entre la capa de presentación (Controladores) y la capa de persistencia (Repositorios),
 * aplicando reglas de negocio y manejando la conversión de Modelos a DTOs.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CategoriaService {

    /** Repositorio utilizado para acceder a los datos de las categorías en la base de datos. */
    private final CategoriaRepository categoriaRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Categorías.
     *
     * @param categoriaRepository Instancia del {@link CategoriaRepository} a utilizar.
     */
    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * Convierte un objeto {@link Categoria} (Modelo) a un objeto {@link CategoriaDTO} (Transferencia de Datos).
     *
     * @param categoria El objeto Modelo a convertir.
     * @return El DTO poblado con los datos de la categoría.
     */
    private CategoriaDTO toDTO(Categoria categoria) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setIdCategoria(categoria.getIdCategoria());
        dto.setNombre(categoria.getNombreCategoria());
        dto.setDescripcion(categoria.getDescripcion());
        dto.setActivo(categoria.isActivo());
        return dto;
    }

    /**
     * Recupera todas las categorías activas de la base de datos y las convierte a DTOs.
     *
     * @return Una {@link List} de objetos {@link CategoriaDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<CategoriaDTO> findAll() throws SQLException {
        return categoriaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca una categoría por su ID y devuelve la información detallada, incluyendo los servicios asociados.
     *
     * @param id El ID de la categoría a buscar.
     * @return El objeto {@link CategoriaDTO} completo, o {@code null} si no se encuentra.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public CategoriaDTO findById(int id) throws SQLException {
        // 1. Buscar la categoría principal
        Categoria categoria = categoriaRepository.findById(id);
        if (categoria == null) {
            return null;
        }

        // 2. Convertir a DTO
        CategoriaDTO dto = toDTO(categoria);

        // 3. Buscar y mapear los servicios asociados
        List<Servicio> servicios = categoriaRepository.findServiciosByCategoriaId(id);
        List<CategoriaDTO.ServicioSimpleDTO> servicioDTOs = servicios.stream()
                .map(s -> new CategoriaDTO.ServicioSimpleDTO(s.getIdServicio(), s.getNombreServicio(), s.getPrecio()))
                .collect(Collectors.toList());

        // 4. Adjuntar la lista de servicios al DTO
        dto.setServicios(servicioDTOs);
        return dto;
    }

    /**
     * Crea y guarda una nueva categoría en la base de datos.
     *
     * @param categoria El objeto {@link Categoria} (Modelo) a guardar.
     * @return El objeto {@link Categoria} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Categoria create(Categoria categoria) throws SQLException {
        return categoriaRepository.save(categoria);
    }

    /**
     * Actualiza la información de una categoría existente.
     *
     * @param id El ID de la categoría a actualizar.
     * @param categoria El objeto {@link Categoria} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Categoria categoria) throws SQLException {
        categoria.setIdCategoria(id); // Asegura que el ID esté configurado para la actualización
        return categoriaRepository.update(categoria);
    }

    /**
     * Desactiva (soft delete) una categoría existente.
     *
     * @param id El ID de la categoría a desactivar.
     * @return {@code true} si la desactivación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return categoriaRepository.softDelete(id);
    }
}