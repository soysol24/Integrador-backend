package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Services.NotificacionService;
import org.pi.dto.NotificacionDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link org.pi.Models.Notificacion}es.
 * Esta capa centraliza la recuperación de notificaciones por usuario y la gestión de su estado de lectura,
 * delegando la lógica de negocio al {@link NotificacionService}.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class NotificacionController {

    /** Servicio de lógica de negocio para la gestión de notificaciones. */
    private final NotificacionService notificacionService;

    /**
     * Constructor que inyecta el servicio de notificaciones.
     *
     * @param notificacionService Instancia del {@link NotificacionService}.
     */
    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    /**
     * Maneja la petición GET para recuperar todas las notificaciones de un usuario específico.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "idUsuario").
     */
    public void getNotificacionesByUsuario(Context ctx) {
        try {
            int idUsuario = Integer.parseInt(ctx.pathParam("idUsuario"));
            List<NotificacionDTO> notificaciones = notificacionService.getNotificacionesByUsuario(idUsuario);
            successResponse(ctx, 200, "Notificaciones recuperadas", notificaciones);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de usuario inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para marcar una notificación como leída.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void marcarComoLeida(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (notificacionService.marcarComoLeida(id)) {
                successResponse(ctx, 200, "Notificación marcada como leída", null);
            } else {
                errorResponse(ctx, 404, "Notificación no encontrada.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de notificación inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para contar el número de notificaciones no leídas de un usuario.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "idUsuario").
     */
    public void contarNoLeidas(Context ctx) {
        try {
            int idUsuario = Integer.parseInt(ctx.pathParam("idUsuario"));
            int count = notificacionService.contarNoLeidas(idUsuario);
            Map<String, Integer> responseData = new HashMap<>();
            responseData.put("noLeidas", count);
            successResponse(ctx, 200, "Contador de notificaciones no leídas", responseData);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de usuario inválido.");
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