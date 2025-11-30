package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Models.Rol;
import org.pi.Services.RolService;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link Rol}es de usuario.
 * Esta capa valida la integridad básica de los datos de entrada, delega la lógica de negocio al
 * {@link RolService} y gestiona las respuestas HTTP.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RolController {

    /** Servicio de lógica de negocio para la gestión de roles. */
    private final RolService rolService;

    /**
     * Constructor que inyecta el servicio de roles.
     *
     * @param rolService Instancia del {@link RolService}.
     */
    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    /**
     * Maneja la petición GET para recuperar todos los roles activos.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getAll(Context ctx) {
        try {
            List<Rol> roles = rolService.findAll();
            successResponse(ctx, 200, "Roles recuperados", roles);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar un rol por su ID.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Rol rol = rolService.findById(id);
            if (rol == null) {
                errorResponse(ctx, 404, "Rol no encontrado.");
                return;
            }
            successResponse(ctx, 200, "Rol encontrado", rol);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de rol inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear un nuevo rol.
     * <p>
     * <b>Validación:</b> Verifica que el nombre del rol sea obligatorio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos del Rol).
     */
    public void create(Context ctx) {
        try {
            Rol rol = ctx.bodyAsClass(Rol.class);
            if (rol.getNombreRol() == null || rol.getNombreRol().trim().isEmpty()) {
                errorResponse(ctx, 400, "El nombre del rol es obligatorio.");
                return;
            }

            Rol rolCreado = rolService.create(rol);

            Map<String, Object> data = new HashMap<>();
            data.put("idRol", rolCreado.getIdRol());
            data.put("nombre", rolCreado.getNombreRol());

            successResponse(ctx, 201, "Rol creado exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar un rol existente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: datos del Rol).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Rol rol = ctx.bodyAsClass(Rol.class);

            if (rolService.findById(id) == null) {
                errorResponse(ctx, 404, "Rol no encontrado para actualizar.");
                return;
            }

            if (rolService.update(id, rol)) {
                successResponse(ctx, 200, "Rol actualizado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar el rol.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de rol inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para desactivar (soft delete) un rol.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (rolService.findById(id) == null) {
                errorResponse(ctx, 404, "Rol no encontrado para eliminar.");
                return;
            }
            if (rolService.delete(id)) {
                successResponse(ctx, 200, "Rol eliminado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar el rol.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de rol inválido.");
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