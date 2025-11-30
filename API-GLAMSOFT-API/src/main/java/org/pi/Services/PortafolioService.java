package org.pi.Services;

import org.pi.Models.Portafolio;
import org.pi.Repositories.PortafolioRepository;
import org.pi.dto.PortafolioDTO;

import java.sql.SQLException;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Portafolio}.
 * Esta capa actúa como intermediario entre los controladores y el repositorio,
 * manejando la persistencia de las entradas del portafolio.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PortafolioService {

    /** Repositorio utilizado para acceder a los datos del portafolio en la base de datos. */
    private final PortafolioRepository portafolioRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Portafolio.
     *
     * @param portafolioRepository Instancia del {@link PortafolioRepository} a utilizar.
     */
    public PortafolioService(PortafolioRepository portafolioRepository) {
        this.portafolioRepository = portafolioRepository;
    }

    /**
     * Recupera una lista de todas las entradas del portafolio en formato DTO.
     *
     * @return Una {@link List} de objetos {@link PortafolioDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<PortafolioDTO> findAll() throws SQLException {
        return portafolioRepository.findAll();
    }

    /**
     * Busca una entrada de portafolio específica por su identificador único.
     *
     * @param id El ID de la imagen del portafolio a buscar.
     * @return El objeto {@link PortafolioDTO} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public PortafolioDTO findById(int id) throws SQLException {
        return portafolioRepository.findById(id);
    }

    /**
     * Crea y guarda una nueva entrada de portafolio en la base de datos.
     *
     * @param portafolio El objeto {@link Portafolio} (Modelo) a guardar.
     * @return El objeto {@link Portafolio} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Portafolio create(Portafolio portafolio) throws SQLException {
        return portafolioRepository.save(portafolio);
    }

    /**
     * Actualiza la información de una entrada de portafolio existente.
     *
     * @param id El ID de la imagen del portafolio a actualizar.
     * @param portafolio El objeto {@link Portafolio} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Portafolio portafolio) throws SQLException {
        portafolio.setIdImagen(id); // Asegura que el ID esté configurado para la actualización
        return portafolioRepository.update(portafolio);
    }

    /**
     * Elimina permanentemente una entrada de portafolio por su ID.
     *
     * @param id El ID de la imagen del portafolio a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return portafolioRepository.delete(id);
    }
}