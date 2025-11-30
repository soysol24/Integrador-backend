package org.pi.Controllers;
import io.javalin.http.Context;
import org.pi.Models.Categoria;
import org.pi.Services.CategoriaService;
import org.pi.dto.CategoriaDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link Categoria}s.
 * Actúa como punto de entrada de la API, delegando la lógica de negocio al {@link CategoriaService}
 * y formateando las respuestas HTTP (JSON) al cliente.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CategoriaController {

    /** Servicio de lógica de negocio para la gestión de categorías. */
    private final CategoriaService categoriaService;

    /**
     * Constructor que inyecta el servicio de categorías.
     *
     * @param categoriaService Instancia del {@link CategoriaService}.
     */
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /**
     * Maneja la petición GET para recuperar todas las categorías.
     * Responde con estado 200 y una lista de {@link CategoriaDTO}.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getAll(Context ctx) {
        try {
            List<CategoriaDTO> categorias = categoriaService.findAll();
            successResponse(ctx, 200, "Categorías recuperadas", categorias);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar una categoría por su ID.
     * Responde con 404 si no se encuentra o 400 si el ID es inválido.
     * La respuesta incluye el detalle de los servicios asociados a la categoría.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            CategoriaDTO categoria = categoriaService.findById(id);
            if (categoria == null) {
                errorResponse(ctx, 404, "Categoría no encontrada.");
                return;
            }
            successResponse(ctx, 200, "Categoría encontrada", categoria);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear una nueva categoría.
     * Realiza una validación de campo obligatorio y delega el guardado al servicio.
     * Responde con estado 201 (Created) si es exitoso.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: {@link Categoria}).
     */
    public void create(Context ctx) {
        try {
            Categoria categoria = ctx.bodyAsClass(Categoria.class);

            // Validación de campo obligatorio
            if (categoria.getNombreCategoria() == null || categoria.getNombreCategoria().trim().isEmpty()) {
                errorResponse(ctx, 400, "El nombre de la categoría es obligatorio.");
                return;
            }

            Categoria categoriaCreada = categoriaService.create(categoria);

            Map<String, Object> data = new HashMap<>();
            data.put("idCategoria", categoriaCreada.getIdCategoria());
            data.put("nombre", categoriaCreada.getNombreCategoria());

            successResponse(ctx, 201, "Categoría creada exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar una categoría existente.
     * Realiza validación de ID de ruta y existencia del recurso.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: {@link Categoria}).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Categoria categoria = ctx.bodyAsClass(Categoria.class);

            if (categoriaService.findById(id) == null) {
                errorResponse(ctx, 404, "Categoría no encontrada para actualizar.");
                return;
            }

            if (categoriaService.update(id, categoria)) {
                successResponse(ctx, 200, "Categoría actualizada exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar la categoría.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para desactivar (soft delete) una categoría.
     * Realiza validación de ID de ruta y existencia del recurso.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (categoriaService.findById(id) == null) {
                errorResponse(ctx, 404, "Categoría no encontrada para eliminar.");
                return;
            }
            if (categoriaService.delete(id)) {
                successResponse(ctx, 200, "Categoría eliminada exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar la categoría.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    // --- Métodos de ayuda ---

    /**
     * Envía una respuesta HTTP de éxito con el código de estado especificado y los datos.
     *
     * @param ctx El contexto de la petición.
     * @param statusCode El código de estado HTTP (e.g., 200, 201).
     * @param message El mensaje de éxito.
     * @param data El objeto de datos a incluir en la respuesta JSON (puede ser null).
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
     *
     * @param ctx El contexto de la petición.
     * @param statusCode El código de estado HTTP (e.g., 400, 404, 500).
     * @param message El mensaje de error.
     */
    private void errorResponse(Context ctx, int statusCode, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        ctx.status(statusCode).json(response);
    }
}