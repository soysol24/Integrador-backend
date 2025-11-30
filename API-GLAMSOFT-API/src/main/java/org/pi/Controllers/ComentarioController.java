package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Models.Comentario;
import org.pi.Services.ComentarioService;
import org.pi.dto.ComentarioDTO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link Comentario}s.
 * Esta capa valida la integridad básica de los datos de entrada, delega la lógica de negocio al
 * {@link ComentarioService} y gestiona las respuestas HTTP.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ComentarioController {

    /** Servicio de lógica de negocio para la gestión de comentarios. */
    private final ComentarioService comentarioService;

    /**
     * Constructor que inyecta el servicio de comentarios.
     *
     * @param comentarioService Instancia del {@link ComentarioService}.
     */
    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    /**
     * Maneja la petición GET para recuperar todos los comentarios activos.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getAll(Context ctx) {
        try {
            List<ComentarioDTO> comentarios = comentarioService.findAll();
            successResponse(ctx, 200, "Comentarios recuperados", comentarios);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar un comentario por su ID.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ComentarioDTO comentario = comentarioService.findById(id);
            if (comentario == null) {
                errorResponse(ctx, 404, "Comentario no encontrado.");
                return;
            }
            successResponse(ctx, 200, "Comentario encontrado", comentario);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de comentario inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar todos los comentarios hechos por un cliente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "idCliente").
     */
    public void getByCliente(Context ctx) {
        try {
            int idCliente = Integer.parseInt(ctx.pathParam("idCliente"));
            List<ComentarioDTO> comentarios = comentarioService.findByCliente(idCliente);
            successResponse(ctx, 200, "Comentarios del cliente recuperados", comentarios);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de cliente inválido.");
        } catch (SQLException e) {
            e.printStackTrace();
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear un nuevo comentario.
     * <p>
     * <b>Validaciones:</b> Verifica la existencia de `idCliente`, `contenido` e `idCita`.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos del comentario).
     */
    public void create(Context ctx) {
        try {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);

            // Validaciones de seguridad
            if (body.get("idCliente") == null || body.get("contenido") == null) {
                errorResponse(ctx, 400, "Faltan datos obligatorios (idCliente o contenido).");
                return;
            }

            Comentario comentario = new Comentario();
            comentario.setIdCliente((Integer) body.get("idCliente"));
            comentario.setComentario((String) body.get("contenido"));

            // Validación de Cita asociada (asumiendo que es obligatorio)
            if (body.get("idCita") != null) {
                comentario.setIdCita((Integer) body.get("idCita"));
            } else {
                errorResponse(ctx, 400, "Es necesario asociar el comentario a una Cita (idCita).");
                return;
            }

            if (comentario.getComentario().trim().isEmpty()) {
                errorResponse(ctx, 400, "El contenido del comentario no puede estar vacío.");
                return;
            }

            Comentario comentarioCreado = comentarioService.create(comentario);

            Map<String, Object> data = new HashMap<>();
            data.put("idComentario", comentarioCreado.getIdComentario());
            data.put("fecha", LocalDateTime.now().toString());

            successResponse(ctx, 201, "Comentario creado exitosamente", data);
        } catch (SQLException e) {
            e.printStackTrace();
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar el contenido de un comentario existente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: {"contenido": "nuevo texto"}).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Map<String, String> body = ctx.bodyAsClass(Map.class);
            String contenido = body.get("contenido");

            if (comentarioService.findById(id) == null) {
                errorResponse(ctx, 404, "Comentario no encontrado para actualizar.");
                return;
            }
            if (contenido == null || contenido.trim().isEmpty()) {
                errorResponse(ctx, 400, "El contenido no puede estar vacío.");
                return;
            }

            Comentario comentario = new Comentario();
            comentario.setComentario(contenido);

            if (comentarioService.update(id, comentario)) {
                successResponse(ctx, 200, "Comentario actualizado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar el comentario.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de comentario inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para desactivar (soft delete) un comentario.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (comentarioService.findById(id) == null) {
                errorResponse(ctx, 404, "Comentario no encontrado para eliminar.");
                return;
            }
            if (comentarioService.delete(id)) {
                successResponse(ctx, 200, "Comentario eliminado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar el comentario.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de comentario inválido.");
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