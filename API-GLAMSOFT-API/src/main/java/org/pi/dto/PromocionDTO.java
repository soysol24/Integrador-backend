package org.pi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información completa y detallada
 * de una promoción o descuento a la capa de presentación.
 * Esta estructura incluye el porcentaje de descuento, las fechas de validez y la lista
 * de servicios asociados con sus precios ya calculados.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PromocionDTO {

    /** Identificador único de la promoción. */
    private int idPromocion;

    /** Nombre descriptivo de la promoción (e.g., "Martes de 2x1"). */
    private String nombre;

    /** Descripción detallada de la promoción. */
    private String descripcion;

    /** Porcentaje de descuento aplicado, utilizando {@link BigDecimal} para precisión monetaria. */
    private BigDecimal porcentajeDescuento; // Usamos BigDecimal para precisión

    /** Fecha en la que la promoción comienza a ser válida. */
    private LocalDate fechaInicio;

    /** Fecha en la que la promoción expira. */
    private LocalDate fechaFin;

    /** Indica si la promoción está activa en la fecha actual (determinado por la lógica de negocio). */
    private boolean activa;

    /** Lista de los servicios asociados, incluyendo el precio con descuento ya calculado. */
    private List<ServicioPromocionDTO> servicios;

    // Getters y Setters

    /** Obtiene el ID de la promoción. */
    public int getIdPromocion() { return idPromocion; }

    /** Establece el ID de la promoción. */
    public void setIdPromocion(int idPromocion) { this.idPromocion = idPromocion; }

    /** Obtiene el nombre de la promoción. */
    public String getNombre() { return nombre; }

    /** Establece el nombre de la promoción. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Obtiene la descripción de la promoción. */
    public String getDescripcion() { return descripcion; }

    /** Establece la descripción de la promoción. */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /** Obtiene el porcentaje de descuento. */
    public BigDecimal getPorcentajeDescuento() { return porcentajeDescuento; }

    /** Establece el porcentaje de descuento. */
    public void setPorcentajeDescuento(BigDecimal porcentajeDescuento) { this.porcentajeDescuento = porcentajeDescuento; }

    /** Obtiene la fecha de inicio. */
    public LocalDate getFechaInicio() { return fechaInicio; }

    /** Establece la fecha de inicio. */
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    /** Obtiene la fecha de fin. */
    public LocalDate getFechaFin() { return fechaFin; }

    /** Establece la fecha de fin. */
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    /** Indica si la promoción está activa. */
    public boolean isActiva() { return activa; }

    /** Establece el estado de actividad. */
    public void setActiva(boolean activa) { this.activa = activa; }

    /** Obtiene la lista de servicios asociados. */
    public List<ServicioPromocionDTO> getServicios() { return servicios; }

    /** Establece la lista de servicios asociados. */
    public void setServicios(List<ServicioPromocionDTO> servicios) { this.servicios = servicios; }
}