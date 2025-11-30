package org.pi.Models;
import java.time.LocalDate;


/**
 * Representa una promoción o descuento aplicable a uno o varios servicios dentro del sistema.
 * Define la duración, el tipo y el valor del descuento ofrecido.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Promocion {

    /** Identificador único de la promoción. */
    private int idPromocion;

    /** Nombre descriptivo de la promoción (e.g., "Martes de 2x1"). */
    private String nombrePromocion;

    /** Tipo de descuento (e.g., "PORCENTAJE" o "MONTO_FIJO"). */
    private String tipoDescuento;

    /** Valor del descuento (e.g., 0.15 para 15% o 100.0 para $100 de descuento). */
    private double descuento;

    /** Fecha en la que la promoción comienza a ser válida. */
    private LocalDate fechaInicio;

    /** Fecha en la que la promoción expira. */
    private LocalDate fechaFin;

    /** Identificador del servicio específico al que aplica esta promoción. */
    private int idServicio;

    /**
     * Constructor completo para inicializar todos los atributos de una Promoción.
     *
     * @param idPromocion Identificador único de la promoción.
     * @param nombrePromocion Nombre descriptivo de la promoción.
     * @param tipoDescuento Tipo de descuento ("PORCENTAJE" o "MONTO_FIJO").
     * @param descuento Valor del descuento a aplicar.
     * @param fechaInicio Fecha de inicio de validez.
     * @param fechaFin Fecha de fin de validez.
     * @param idServicio ID del servicio al que aplica la promoción.
     */
    public Promocion(int idPromocion, String nombrePromocion, String tipoDescuento,
                     double descuento, LocalDate fechaInicio, LocalDate fechaFin, int idServicio) {
        this.idPromocion = idPromocion;
        this.nombrePromocion = nombrePromocion;
        this.tipoDescuento = tipoDescuento;
        this.descuento = descuento;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.idServicio = idServicio;
    }


    /**
     * Constructor utilizado para crear promociones que aún no están vinculadas a un servicio específico,
     * o que aplican a todos los servicios.
     *
     * @param idPromocion Identificador único de la promoción.
     * @param nombrePromocion Nombre descriptivo de la promoción.
     * @param tipoDescuento Tipo de descuento ("PORCENTAJE" o "MONTO_FIJO").
     * @param descuento Valor del descuento a aplicar.
     * @param fechaInicio Fecha de inicio de validez.
     * @param fechaFin Fecha de fin de validez.
     */
    public Promocion(int idPromocion, String nombrePromocion,
                     String tipoDescuento, double descuento, LocalDate fechaInicio, LocalDate fechaFin) {
        this.idPromocion = idPromocion;
        this.nombrePromocion = nombrePromocion;
        this.tipoDescuento = tipoDescuento;
        this.descuento = descuento;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    /**
     * Constructor por defecto.
     * Inicializa una nueva instancia de Promocion con valores predeterminados.
     */
    public Promocion() {
    }

    // Getters y Setters

    /**
     * Obtiene el identificador único de la promoción.
     *
     * @return El ID de la promoción.
     */
    public int getIdPromocion() {
        return idPromocion;
    }

    /**
     * Establece el identificador único de la promoción.
     *
     * @param idPromocion El nuevo ID de la promoción.
     */
    public void setIdPromocion(int idPromocion) {
        this.idPromocion = idPromocion;
    }

    /**
     * Obtiene el nombre descriptivo de la promoción.
     *
     * @return El nombre de la promoción.
     */
    public String getNombrePromocion() {
        return nombrePromocion;
    }

    /**
     * Establece el nombre descriptivo de la promoción.
     *
     * @param nombrePromocion El nuevo nombre de la promoción.
     */
    public void setNombrePromocion(String nombrePromocion) {
        this.nombrePromocion = nombrePromocion;
    }

    /**
     * Obtiene el tipo de descuento de la promoción.
     *
     * @return El tipo de descuento ("PORCENTAJE" o "MONTO_FIJO").
     */
    public String getTipoDescuento() {
        return tipoDescuento;
    }

    /**
     * Establece el tipo de descuento de la promoción.
     *
     * @param tipoDescuento El nuevo tipo de descuento.
     */
    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    /**
     * Obtiene el valor del descuento.
     *
     * @return El valor numérico del descuento.
     */
    public double getDescuento() {
        return descuento;
    }

    /**
     * Establece el valor del descuento.
     *
     * @param descuento El nuevo valor numérico del descuento.
     */
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    /**
     * Obtiene la fecha de inicio de validez de la promoción.
     *
     * @return El objeto {@link LocalDate} de la fecha de inicio.
     */
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Establece la fecha de inicio de validez de la promoción.
     *
     * @param fechaInicio La nueva fecha de inicio.
     */
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * Obtiene la fecha de fin de validez de la promoción.
     *
     * @return El objeto {@link LocalDate} de la fecha de fin.
     */
    public LocalDate getFechaFin() {
        return fechaFin;
    }

    /**
     * Establece la fecha de fin de validez de la promoción.
     *
     * @param fechaFin La nueva fecha de fin.
     */
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     * Obtiene el identificador del servicio al que aplica la promoción.
     *
     * @return El ID del servicio.
     */
    public int getIdServicio() {
        return idServicio;
    }

    /**
     * Establece el identificador del servicio al que aplica la promoción.
     *
     * @param idServicio El nuevo ID del servicio.
     */
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
}