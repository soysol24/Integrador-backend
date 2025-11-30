package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Models.Estilista;
import org.pi.Services.EstilistaService;
import org.pi.dto.EstilistaDTO;
import com.password4j.Password;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión de {@link Estilista}s.
 * Esta capa valida los datos básicos de entrada, realiza el hashing de la contraseña en la creación
 * y gestiona las respuestas HTTP, incluyendo la respuesta de conflicto (409) para reglas de negocio.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EstilistaController {

    /** Servicio de lógica de negocio para la gestión de estilistas. */
    private final EstilistaService estilistaService;

    /**
     * Constructor que inyecta el servicio de estilistas.
     *
     * @param estilistaService Instancia del {@link EstilistaService}.
     */
    public EstilistaController(EstilistaService estilistaService) {
        this.estilistaService = estilistaService;
    }

    /**
     * Maneja la petición GET para recuperar todos los estilistas.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getAll(Context ctx) {
        try {
            List<EstilistaDTO> estilistas = estilistaService.findAll();
            successResponse(ctx, 200, "Estilistas recuperados", estilistas);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar un estilista por su ID.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            EstilistaDTO estilista = estilistaService.findById(id);
            if (estilista == null) {
                errorResponse(ctx, 404, "Estilista no encontrado.");
                return;
            }
            successResponse(ctx, 200, "Estilista encontrado", estilista);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de estilista inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para crear un nuevo estilista.
     * <p>
     * <b>Proceso:</b> Valida campos obligatorios, hashea la contraseña y delega al servicio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos de Estilista).
     */
    public void create(Context ctx) {
        try {
            Estilista estilista = ctx.bodyAsClass(Estilista.class);

            if (estilista.getNombre() == null || estilista.getEmail() == null || estilista.getPassword() == null) {
                errorResponse(ctx, 400, "Nombre, email y contraseña son obligatorios.");
                return;
            }

            // Lógica de Seguridad: Hashear la contraseña antes de guardar
            estilista.setPassword(Password.hash(estilista.getPassword()).withBcrypt().getResult());

            Estilista estilistaCreado = estilistaService.create(estilista);

            Map<String, Object> data = new HashMap<>();
            data.put("idEstilista", estilistaCreado.getIdEmpleado());
            data.put("nombre", estilistaCreado.getNombre());
            data.put("especialidad", estilistaCreado.getPuesto());

            successResponse(ctx, 201, "Estilista creado exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar la información de un estilista existente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: datos de Estilista).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Estilista estilista = ctx.bodyAsClass(Estilista.class);

            if (estilistaService.findById(id) == null) {
                errorResponse(ctx, 404, "Estilista no encontrado para actualizar.");
                return;
            }

            if (estilistaService.update(id, estilista)) {
                successResponse(ctx, 200, "Estilista actualizado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar el estilista.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de estilista inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para eliminar un estilista.
     * <p>
     * <b>Lógica de Negocio:</b> Captura {@link IllegalStateException} para devolver 409 (Conflict)
     * si el estilista tiene citas activas.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (estilistaService.findById(id) == null) {
                errorResponse(ctx, 404, "Estilista no encontrado para eliminar.");
                return;
            }
            if (estilistaService.delete(id)) {
                successResponse(ctx, 200, "Estilista eliminado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar el estilista.");
            }
        } catch (IllegalStateException e) {
            errorResponse(ctx, 409, e.getMessage()); // 409 Conflict: Citas activas
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de estilista inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para encontrar estilistas que ofrecen un servicio específico.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "idServicio").
     */
    public void getEstilistasByServicio(Context ctx) {
        try {
            int idServicio = Integer.parseInt(ctx.pathParam("idServicio"));
            List<EstilistaDTO> estilistas = estilistaService.getEstilistasByServicio(idServicio);
            successResponse(ctx, 200, "Estilistas que ofrecen el servicio recuperados", estilistas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error al obtener estilistas: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para asignar un nuevo servicio a un estilista.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: idEstilista, idServicio).
     */
    public void createServicio(Context ctx) {
        try {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            Integer idEstilista = parseIntSafe(body.get("idEstilista"));
            Integer idServicio = parseIntSafe(body.get("idServicio"));

            if (idEstilista == null || idServicio == null) {
                ctx.status(400).json(Map.of("error", "Faltan datos (idEstilista, idServicio)"));
                return;
            }

            if (estilistaService.createServicio(idEstilista, idServicio)) {
                ctx.status(201).json(Map.of("status", "success", "message", "Servicio asignado"));
            } else {
                ctx.status(400).json(Map.of("error", "No se pudo asignar"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(500).json(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Maneja la petición POST para asignar un nuevo bloque de horario a un estilista.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: idEstilista, diaSemana, horaInicio, horaFin).
     */
    public void createHorario(Context ctx) {
        try {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            Integer idEstilista = parseIntSafe(body.get("idEstilista"));
            String dia = (String) body.get("diaSemana");
            String inicio = (String) body.get("horaInicio");
            String fin = (String) body.get("horaFin");

            if (idEstilista == null || dia == null) {
                ctx.status(400).json(Map.of("error", "Faltan datos del horario"));
                return;
            }

            if (estilistaService.createHorario(idEstilista, dia, inicio, fin)) {
                ctx.status(201).json(Map.of("status", "success", "message", "Horario asignado"));
            } else {
                ctx.status(400).json(Map.of("error", "No se pudo asignar el horario"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(500).json(Map.of("error", e.getMessage()));
        }
    }

    // Helper privado para evitar errores de cast (String a Integer)
    private Integer parseIntSafe(Object value) {
        if (value == null) return null;
        if (value instanceof Number) return ((Number) value).intValue();
        try { return Integer.parseInt(value.toString()); } catch (Exception e) { return null; }
    }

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