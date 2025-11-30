package org.pi.dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) utilizado para transferir la información detallada de una categoría.
 * Incluye la lista de servicios simples asociados, lo que facilita la presentación de datos
 * jerárquicos a los clientes de la API.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CategoriaDTO {

    /** Identificador único de la categoría. */
    private int idCategoria;

    /** Nombre de la categoría (e.g., "Cortes de Cabello"). */
    private String nombre;

    /** Descripción del propósito de la categoría. */
    private String descripcion;

    /** Estado de actividad de la categoría. */
    private boolean activo;

    /** Lista de los servicios asociados a esta categoría en formato simple (DTO anidado). */
    private List<ServicioSimpleDTO> servicios;

    // Getters y Setters

    /**
     * Obtiene el ID de la categoría.
     * @return El ID de la categoría.
     */
    public int getIdCategoria() { return idCategoria; }

    /**
     * Establece el ID de la categoría.
     * @param idCategoria El nuevo ID.
     */
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    /**
     * Obtiene el nombre de la categoría.
     * @return El nombre.
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre de la categoría.
     * @param nombre El nuevo nombre.
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Obtiene la descripción de la categoría.
     * @return La descripción.
     */
    public String getDescripcion() { return descripcion; }

    /**
     * Establece la descripción de la categoría.
     * @param descripcion La nueva descripción.
     */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /**
     * Indica si la categoría está activa.
     * @return {@code true} si está activa.
     */
    public boolean isActivo() { return activo; }

    /**
     * Establece el estado de actividad de la categoría.
     * @param activo El nuevo estado.
     */
    public void setActivo(boolean activo) { this.activo = activo; }

    /**
     * Obtiene la lista de servicios asociados.
     * @return La lista de {@link ServicioSimpleDTO}.
     */
    public List<ServicioSimpleDTO> getServicios() { return servicios; }

    /**
     * Establece la lista de servicios asociados.
     * @param servicios La nueva lista de {@link ServicioSimpleDTO}.
     */
    public void setServicios(List<ServicioSimpleDTO> servicios) { this.servicios = servicios; }

    /**
     * DTO anidado para transferir información esencial y concisa de un servicio
     * cuando es consultado dentro del contexto de una {@link CategoriaDTO}.
     */
    public static class ServicioSimpleDTO {

        /** Identificador único del servicio. */
        private int idServicio;

        /** Nombre del servicio. */
        private String nombre;

        /** Precio del servicio. */
        private double precio;

        /**
         * Constructor para crear un DTO simple de servicio.
         *
         * @param idServicio ID del servicio.
         * @param nombre Nombre del servicio.
         * @param precio Precio del servicio.
         */
        public ServicioSimpleDTO(int idServicio, String nombre, double precio) {
            this.idServicio = idServicio;
            this.nombre = nombre;
            this.precio = precio;
        }

        /**
         * Obtiene el ID del servicio.
         * @return El ID del servicio.
         */
        public int getIdServicio() { return idServicio; }

        /**
         * Obtiene el nombre del servicio.
         * @return El nombre del servicio.
         */
        public String getNombre() { return nombre; }

        /**
         * Obtiene el precio del servicio.
         * @return El precio.
         */
        public double getPrecio() { return precio; }
    }
}