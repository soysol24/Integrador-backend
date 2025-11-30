package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Models.Portafolio;
import org.pi.Services.PortafolioService;
import org.pi.dto.PortafolioDTO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link Portafolio}s.
 * Esta capa valida la existencia de campos obligatorios, delega las operaciones CRUD al
 * {@link PortafolioService} y gestiona las respuestas HTTP.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PortafolioController {

    /** Servicio de lógica de negocio para la gestión del portafolio. */
    private final PortafolioService portafolioService;

    /**
     * Constructor que inyecta el servicio de portafolio.
     *
     * @param portafolioService Instancia del {@link PortafolioService}.
     */
    public PortafolioController(PortafolioService portafolioService) {
        this.portafolioService = portafolioService;
    }

    /**
     * Maneja la petición GET para recuperar todas las entradas del portafolio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getAll(Context ctx) {
        try {
            List<PortafolioDTO> portafolios = portafolioService.findAll();
            successResponse(ctx, 200, "Portafolio recuperado", portafolios);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar una entrada de portafolio por su ID.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PortafolioDTO portafolio = portafolioService.findById(id);
            if (portafolio == null) {
                errorResponse(ctx, 404, "Entrada de portafolio no encontrada.");
                return;
            }
            successResponse(ctx, 200, "Entrada de portafolio encontrada", portafolio);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de portafolio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear una nueva entrada de portafolio.
     * <p>
     * <b>Validación:</b> Verifica que el título y la URL sean obligatorios.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos de Portafolio).
     */
    public void create(Context ctx) {
        try {
            Portafolio portafolio = ctx.bodyAsClass(Portafolio.class);

            if (portafolio.getTitulo() == null || portafolio.getUrl() == null) {
                errorResponse(ctx, 400, "Título y URL de la imagen son obligatorios.");
                return;
            }

            Portafolio portafolioCreado = portafolioService.create(portafolio);

            Map<String, Object> data = new HashMap<>();
            data.put("idImagen", portafolioCreado.getIdImagen());
            data.put("titulo", portafolioCreado.getTitulo());
            data.put("fecha", LocalDateTime.now().toString());

            successResponse(ctx, 201, "Portafolio creado exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar una entrada de portafolio existente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: datos de Portafolio).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Portafolio portafolio = ctx.bodyAsClass(Portafolio.class);

            if (portafolioService.findById(id) == null) {
                errorResponse(ctx, 404, "Entrada de portafolio no encontrada para actualizar.");
                return;
            }

            if (portafolioService.update(id, portafolio)) {
                successResponse(ctx, 200, "Portafolio actualizado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar la entrada del portafolio.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de portafolio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para eliminar una entrada de portafolio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (portafolioService.findById(id) == null) {
                errorResponse(ctx, 404, "Entrada de portafolio no encontrada para eliminar.");
                return;
            }
            if (portafolioService.delete(id)) {
                successResponse(ctx, 200, "Portafolio eliminado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar la entrada del portafolio.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de portafolio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    // --- Métodos de ayuda ---

    /**
     * Envía una respuesta HTTP de éxito con el código de estado especificado y los datos.
     */
    private void successResponse(Context ctx, int statusCode, String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        if (data != null) {
            response.put("data", data);
        }
        ctx.status(statusCode).json(response);
    }

    /**
     * Envía una respuesta HTTP de error con el código de estado y el mensaje especificados.
     */
    private void errorResponse(Context ctx, int statusCode, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        ctx.status(statusCode).json(response);
    }
}