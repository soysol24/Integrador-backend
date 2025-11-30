package org.pi.Services;

import org.pi.Models.Promocion;
import org.pi.Models.Servicio;
import org.pi.Repositories.PromocionRepository;
import org.pi.dto.PromocionDTO;
import org.pi.dto.ServicioPromocionDTO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones CRUD y consultas
 * de la entidad {@link Promocion}.
 * Esta capa es responsable de calcular los precios finales con descuento, verificar la validez
 * de la promoción por fecha y manejar la relación con los servicios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PromocionService {

    /** Repositorio utilizado para acceder a los datos de las promociones en la base de datos. */
    private final PromocionRepository promocionRepository;

    /**
     * Constructor que inyecta la dependencia del Repositorio de Promociones.
     *
     * @param promocionRepository Instancia del {@link PromocionRepository} a utilizar.
     */
    public PromocionService(PromocionRepository promocionRepository) {
        this.promocionRepository = promocionRepository;
    }

    /**
     * Convierte un objeto {@link Promocion} (Modelo) a un objeto {@link PromocionDTO} (Transferencia de Datos).
     * Determina si la promoción está activa basándose en la fecha actual y su rango de validez.
     *
     * @param promo El objeto Modelo a convertir.
     * @return El DTO poblado con los datos de la promoción y su estado de actividad.
     */
    private PromocionDTO toDTO(Promocion promo) {
        PromocionDTO dto = new PromocionDTO();
        dto.setIdPromocion(promo.getIdPromocion());
        dto.setNombre(promo.getNombrePromocion());
        // Asume que el campo 'descuento' contiene el porcentaje directamente (e.g., 15.0 para 15%)
        dto.setPorcentajeDescuento(BigDecimal.valueOf(promo.getDescuento()));
        dto.setFechaInicio(promo.getFechaInicio());
        dto.setFechaFin(promo.getFechaFin());

        // Lógica de negocio para determinar la actividad
        LocalDate hoy = LocalDate.now();
        boolean enRango = !hoy.isBefore(promo.getFechaInicio()) && !hoy.isAfter(promo.getFechaFin());
        dto.setActiva(enRango);

        return dto;
    }

    /**
     * Recupera todas las promociones del sistema y las convierte a DTOs.
     *
     * @return Una {@link List} de objetos {@link PromocionDTO}.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<PromocionDTO> findAll() throws SQLException {
        return promocionRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca una promoción por su ID, la convierte a DTO y le adjunta la lista de servicios con los precios ya calculados.
     *
     * @param id El ID de la promoción a buscar.
     * @return El objeto {@link PromocionDTO} detallado, incluyendo servicios y precios finales.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public PromocionDTO findById(int id) throws SQLException {
        Promocion promo = promocionRepository.findById(id);
        if (promo == null) return null;

        PromocionDTO dto = toDTO(promo);
        // Lógica de negocio: Calcular el precio con descuento para cada servicio asociado.
        dto.setServicios(getServiciosConDescuento(id, BigDecimal.valueOf(promo.getDescuento())));
        return dto;
    }

    /**
     * Crea y guarda una nueva promoción.
     *
     * @param promo El objeto {@link Promocion} (Modelo) a guardar.
     * @return El objeto {@link Promocion} guardado con el ID generado.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public Promocion create(Promocion promo) throws SQLException {
        return promocionRepository.save(promo);
    }

    /**
     * Actualiza la información de una promoción existente.
     *
     * @param id El ID de la promoción a actualizar.
     * @param promo El objeto {@link Promocion} con los nuevos datos.
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean update(int id, Promocion promo) throws SQLException {
        promo.setIdPromocion(id); // Asegura que el ID esté configurado para la actualización
        return promocionRepository.update(promo);
    }

    /**
     * Elimina permanentemente una promoción por su ID.
     *
     * @param id El ID de la promoción a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean delete(int id) throws SQLException {
        return promocionRepository.delete(id);
    }

    /**
     * Asocia un servicio a una promoción.
     *
     * @param idPromocion El ID de la promoción.
     * @param idServicio El ID del servicio a asociar.
     * @return {@code true} si la asociación fue exitosa.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public boolean addServicioToPromocion(int idPromocion, int idServicio) throws SQLException {
        // Podría incluir lógica de validación aquí para asegurar que ambos IDs existen.
        return promocionRepository.addServicioToPromocion(idPromocion, idServicio);
    }

    /**
     * Lógica de negocio: Obtiene todos los servicios asociados a una promoción y calcula su precio final aplicando el descuento.
     * Utiliza {@link BigDecimal} para cálculos monetarios precisos.
     *
     * @param idPromocion El ID de la promoción.
     * @param descuento El porcentaje de descuento (ej: 15.0).
     * @return Una {@link List} de objetos {@link ServicioPromocionDTO} con los precios calculados.
     * @throws SQLException Si ocurre un error en la capa de persistencia.
     */
    public List<ServicioPromocionDTO> getServiciosConDescuento(int idPromocion, BigDecimal descuento) throws SQLException {
        List<Servicio> servicios = promocionRepository.findServiciosByPromocionId(idPromocion);
        BigDecimal cien = new BigDecimal("100");
        // Calcula el factor de multiplicación (ej: 100 - 15) / 100 = 0.85
        BigDecimal factorDescuento = cien.subtract(descuento).divide(cien, 4, RoundingMode.HALF_UP);

        return servicios.stream().map(s -> {
            ServicioPromocionDTO dto = new ServicioPromocionDTO();
            dto.setIdServicio(s.getIdServicio());
            dto.setNombre(s.getNombreServicio());
            dto.setPrecioOriginal(BigDecimal.valueOf(s.getPrecio()).setScale(2, RoundingMode.HALF_UP));
            dto.setDescuento(descuento);
            // Aplica el descuento: PrecioOriginal * FactorDescuento
            dto.setPrecioConDescuento(dto.getPrecioOriginal().multiply(factorDescuento).setScale(2, RoundingMode.HALF_UP));
            return dto;
        }).collect(Collectors.toList());
    }
}