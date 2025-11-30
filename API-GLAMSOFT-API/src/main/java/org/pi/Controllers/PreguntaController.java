package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Services.PreguntaService;
import org.pi.dto.PreguntaFormularioDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link org.pi.Models.Pregunta}s.
 * Esta capa es responsable de obtener las preguntas asociadas a un servicio, validar los IDs de ruta,
 * y gestionar las operaciones CRUD delegadas al {@link PreguntaService}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaController {

    /** Servicio de lógica de negocio para la gestión de preguntas. */
    private final PreguntaService preguntaService;

    /**
     * Constructor que inyecta el servicio de preguntas.
     *
     * @param preguntaService Instancia del {@link PreguntaService}.
     */
    public PreguntaController(PreguntaService preguntaService) {
        this.preguntaService = preguntaService;
    }

    /**
     * Maneja la petición GET para recuperar todas las preguntas activas asociadas a un servicio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "idServicio").
     */
    public void getPreguntasByServicio(Context ctx) {
        try {
            int idServicio = Integer.parseInt(ctx.pathParam("idServicio"));
            List<PreguntaFormularioDTO> preguntas = preguntaService.getPreguntasByServicio(idServicio);
            successResponse(ctx, 200, "Preguntas del servicio recuperadas", preguntas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear una nueva pregunta.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: {@link PreguntaFormularioDTO}).
     */
    public void create(Context ctx) {
        try {
            PreguntaFormularioDTO dto = ctx.bodyAsClass(PreguntaFormularioDTO.class);
            preguntaService.create(dto);
            successResponse(ctx, 201, "Pregunta creada exitosamente", null);
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar una pregunta existente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: {@link PreguntaFormularioDTO}).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PreguntaFormularioDTO dto = ctx.bodyAsClass(PreguntaFormularioDTO.class);
            if (preguntaService.update(id, dto)) {
                successResponse(ctx, 200, "Pregunta actualizada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Pregunta no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para desactivar (soft delete) una pregunta.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (preguntaService.delete(id)) {
                successResponse(ctx, 200, "Pregunta eliminada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Pregunta no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al eliminar la pregunta: " + e.getMessage());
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