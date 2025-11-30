package org.pi.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información de un servicio
 * cuando es asociado y consultado dentro de una promoción específica.
 * Esta estructura incluye el precio original y el precio final ya calculado con el descuento aplicado,
 * utilizando {@link BigDecimal} para la precisión monetaria.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ServicioPromocionDTO {

    /** Identificador único del servicio. */
    private int idServicio;

    /** Nombre del servicio. */
    private String nombre;

    /** Precio original del servicio antes de aplicar cualquier descuento. */
    private BigDecimal precioOriginal;

    /** Precio final del servicio después de aplicar el descuento de la promoción. */
    private BigDecimal precioConDescuento;

    /** Porcentaje de descuento aplicado al servicio. */
    private BigDecimal descuento;

    // Getters y Setters

    /** Obtiene el ID del servicio. */
    public int getIdServicio() { return idServicio; }

    /** Establece el ID del servicio. */
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    /** Obtiene el nombre del servicio. */
    public String getNombre() { return nombre; }

    /** Establece el nombre del servicio. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Obtiene el precio original. */
    public BigDecimal getPrecioOriginal() { return precioOriginal; }

    /** Establece el precio original. */
    public void setPrecioOriginal(BigDecimal precioOriginal) { this.precioOriginal = precioOriginal; }

    /** Obtiene el precio con descuento. */
    public BigDecimal getPrecioConDescuento() { return precioConDescuento; }

    /** Establece el precio con descuento. */
    public void setPrecioConDescuento(BigDecimal precioConDescuento) { this.precioConDescuento = precioConDescuento; }

    /** Obtiene el descuento aplicado. */
    public BigDecimal getDescuento() { return descuento; }

    /** Establece el descuento aplicado. */
    public void setDescuento(BigDecimal descuento) { this.descuento = descuento; }
}