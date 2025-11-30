package org.pi.dto;

/**
 * Data Transfer Object (DTO) simple utilizado para recibir y transferir la razón textual
 * por la cual una cita es rechazada o cancelada.
 * Esta estructura simplifica el manejo del cuerpo de la petición HTTP que solo contiene este campo.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RechazoCitaDTO {

    /** Cadena de texto que contiene el motivo o la justificación del rechazo/cancelación. */
    private String razonRechazo;

    /**
     * Obtiene la razón del rechazo.
     * @return La razón textual.
     */
    public String getRazonRechazo() {
        return razonRechazo;
    }

    /**
     * Establece la razón del rechazo.
     * @param razonRechazo La nueva razón textual.
     */
    public void setRazonRechazo(String razonRechazo) {
        this.razonRechazo = razonRechazo;
    }
}