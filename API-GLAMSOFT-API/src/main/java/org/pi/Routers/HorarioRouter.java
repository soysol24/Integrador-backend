package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.HorarioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Horario}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de bloques de horario al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class HorarioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Horario. */
    private final HorarioController horarioController;

    /**
     * Constructor que inyecta el {@link HorarioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public HorarioRouter(HorarioController controller) {
        this.horarioController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Horario.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/horarios: Obtener todos los horarios.</li>
     * <li>POST /api/horarios: Crear un nuevo horario.</li>
     * <li>GET /api/horarios/{id}: Obtener horario por ID.</li>
     * <li>PUT /api/horarios/{id}: Actualizar horario por ID.</li>
     * <li>DELETE /api/horarios/{id}: Eliminar (soft delete) horario por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/horarios", horarioController::getAll);
        app.post("/api/horarios", horarioController::create);
        app.get("/api/horarios/{id}", horarioController::getById);
        app.put("/api/horarios/{id}", horarioController::update);
        app.delete("/api/horarios/{id}", horarioController::delete);
    }
}