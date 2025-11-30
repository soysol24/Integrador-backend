package org.pi.Controllers;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.javalin.http.Context;
import org.pi.Models.Cita;
import org.pi.Services.CitaService;
import org.pi.dto.CitaDTO;
import org.pi.dto.RechazoCitaDTO;
import org.pi.dto.RespuestaFormularioDTO;

import java.lang.reflect.Type;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controlador HTTP encargado de manejar las peticiones web para la gestión del ciclo de vida de las {@link Cita}s.
 * Actúa como punto de entrada de la API, recibiendo los datos del usuario, delegando la lógica
 * de negocio al {@link CitaService} y formateando las respuestas HTTP (JSON).
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CitaController {

    /** Servicio de lógica de negocio para la gestión de citas. */
    private final CitaService citaService;

    /**
     * Constructor que inyecta el servicio de citas.
     *
     * @param citaService Instancia del {@link CitaService}.
     */
    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    /**
     * Maneja la petición POST para crear una nueva cita.
     * <p>
     * <b>Proceso:</b> Convierte los campos de fecha/hora de String a {@link LocalDateTime},
     * deserializa las respuestas del formulario de JSON y delega al servicio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos de la cita).
     */
    public void create(Context ctx) {
        try {
            // Se usa Map.class para manejar la estructura dinámica, incluyendo la lista de servicios y respuestas.
            Map<String, Object> body = ctx.bodyAsClass(Map.class);

            Cita nuevaCita = new Cita();
            nuevaCita.setIdCliente((Integer) body.get("idCliente"));
            nuevaCita.setIdEstilista((Integer) body.get("idEstilista"));
            nuevaCita.setNotas((String) body.get("notas"));

            // Conversión de fecha y hora
            LocalDate fecha = LocalDate.parse((String) body.get("fecha"));
            LocalTime hora = LocalTime.parse((String) body.get("hora"));
            nuevaCita.setFechaHoraCita(LocalDateTime.of(fecha, hora));

            // Servicios (asumimos que la lista es directamente mapeable)
            List<Integer> servicios = (List<Integer>) body.get("servicios");

            // Deserialización manual de la lista de RespuestasFormularioDTO que viene anidada
            Type listType = new TypeToken<List<RespuestaFormularioDTO>>() {}.getType();
            List<RespuestaFormularioDTO> respuestas = new Gson().fromJson(new Gson().toJson(body.get("respuestasFormulario")), listType);

            citaService.create(nuevaCita, servicios, respuestas);

            successResponse(ctx, 201, "Cita creada, pendiente de aprobación", null);

        } catch (IllegalArgumentException e) {
            errorResponse(ctx, 400, e.getMessage());
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            // Captura errores de parsing, null pointers, etc.
            errorResponse(ctx, 400, "Formato de JSON inválido o datos faltantes: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar la fecha/hora o estilista de una cita.
     * <p>
     * <b>Proceso:</b> Recupera la cita existente para usarla como base, aplica solo los campos
     * que vienen en el body (si existen) y delega la validación al servicio.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: campos a actualizar).
     */
    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Map<String, Object> body = ctx.bodyAsClass(Map.class);

            CitaDTO citaExistente = citaService.findById(id);
            if (citaExistente == null) {
                errorResponse(ctx, 404, "Cita no encontrada.");
                return;
            }

            // Usar la información existente como base (Manejo de PATCH-like)
            Cita citaActualizada = new Cita();
            citaActualizada.setFechaHoraCita(citaExistente.getFechaHoraCita());
            citaActualizada.setIdEstilista(citaExistente.getIdEstilista());
            citaActualizada.setNotas(citaExistente.getNotas());

            // Sobreescribir solo si el body lo provee
            if (body.containsKey("fecha") && body.containsKey("hora")) {
                LocalDate fecha = LocalDate.parse((String) body.get("fecha"));
                LocalTime hora = LocalTime.parse((String) body.get("hora"));
                citaActualizada.setFechaHoraCita(LocalDateTime.of(fecha, hora));
            }
            if (body.containsKey("idEstilista")) {
                citaActualizada.setIdEstilista((Integer) body.get("idEstilista"));
            }
            if (body.containsKey("notas")) {
                citaActualizada.setNotas((String) body.get("notas"));
            }

            citaService.update(id, citaActualizada);
            successResponse(ctx, 200, "Cita actualizada exitosamente", null);

        } catch (IllegalArgumentException e) {
            errorResponse(ctx, 400, e.getMessage());
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para aprobar una cita pendiente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void aprobarCita(Context ctx) {
        try {
            int idCita = Integer.parseInt(ctx.pathParam("id"));
            int adminId = 1; // ID de administrador (Placeholder, debería venir del token o sesión)
            if (citaService.aprobarCita(idCita, adminId)) {
                successResponse(ctx, 200, "Cita aprobada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Cita no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al aprobar la cita: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para rechazar una cita pendiente.
     * Requiere que la razón del rechazo se envíe en el cuerpo.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: {@link RechazoCitaDTO}).
     */
    public void rechazarCita(Context ctx) {
        try {
            int idCita = Integer.parseInt(ctx.pathParam("id"));
            RechazoCitaDTO dto = ctx.bodyAsClass(RechazoCitaDTO.class);
            if (citaService.rechazarCita(idCita, dto.getRazonRechazo())) {
                successResponse(ctx, 200, "Cita rechazada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Cita no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al rechazar la cita: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para marcar una cita como completada.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void completarCita(Context ctx) {
        try {
            int idCita = Integer.parseInt(ctx.pathParam("id"));
            if (citaService.completarCita(idCita)) {
                successResponse(ctx, 200, "Cita marcada como completada", null);
            } else {
                errorResponse(ctx, 404, "Cita no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al completar la cita: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para cancelar una cita.
     * Requiere que la razón de la cancelación se envíe en el cuerpo.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: {@link RechazoCitaDTO}).
     */
    public void cancelarCita(Context ctx) {
        try {
            int idCita = Integer.parseInt(ctx.pathParam("id"));
            RechazoCitaDTO dto = ctx.bodyAsClass(RechazoCitaDTO.class);
            if (citaService.cancelarCita(idCita, dto.getRazonRechazo())) {
                successResponse(ctx, 200, "Cita cancelada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Cita no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al cancelar la cita: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar todas las citas que están pendientes de aprobación.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void getCitasPendientes(Context ctx) {
        try {
            List<CitaDTO> citas = citaService.getCitasPendientes();
            successResponse(ctx, 200, "Citas pendientes recuperadas", citas);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar todas las citas, con filtros opcionales por estado y fecha.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (queryParam "estado" y "fecha").
     */
    public void getAll(Context ctx) {
        try {
            String estado = ctx.queryParam("estado");
            String fecha = ctx.queryParam("fecha");
            List<CitaDTO> citas = citaService.findAll(estado, fecha);
            successResponse(ctx, 200, "Citas recuperadas", citas);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar una cita por su ID.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            CitaDTO cita = citaService.findById(id);
            if (cita == null) {
                errorResponse(ctx, 404, "Cita no encontrada.");
                return;
            }
            successResponse(ctx, 200, "Cita encontrada", cita);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de cita inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar todas las citas asociadas a un cliente.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getByCliente(Context ctx) {
        try {
            int idCliente = Integer.parseInt(ctx.pathParam("id"));
            List<CitaDTO> citas = citaService.findByCliente(idCliente);
            successResponse(ctx, 200, "Citas del cliente recuperadas", citas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de cliente inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar todas las citas asignadas a un estilista.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getByEstilista(Context ctx) {
        try {
            int idEstilista = Integer.parseInt(ctx.pathParam("id"));
            List<CitaDTO> citas = citaService.findByEstilista(idEstilista);
            successResponse(ctx, 200, "Citas del estilista recuperadas", citas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de estilista inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar citas por semana y año.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "semana" y "year").
     */
    public void getByWeek(Context ctx) {
        try {
            int semana = Integer.parseInt(ctx.pathParam("semana"));
            int year = Integer.parseInt(ctx.pathParam("year"));
            List<CitaDTO> citas = citaService.findByWeek(semana, year);
            successResponse(ctx, 200, "Citas de la semana recuperadas", citas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "Semana o año inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar citas por mes y año.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "mes" y "year").
     */
    public void getByMonth(Context ctx) {
        try {
            int mes = Integer.parseInt(ctx.pathParam("mes"));
            int year = Integer.parseInt(ctx.pathParam("year"));
            List<CitaDTO> citas = citaService.findByMonth(mes, year);
            successResponse(ctx, 200, "Citas del mes recuperadas", citas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "Mes o año inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar citas por año.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "year").
     */
    public void getByYear(Context ctx) {
        try {
            int year = Integer.parseInt(ctx.pathParam("year"));
            List<CitaDTO> citas = citaService.findByYear(year);
            successResponse(ctx, 200, "Citas del año recuperadas", citas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "Año inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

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