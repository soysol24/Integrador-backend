package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.CitaController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Cita}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de citas, incluyendo las transiciones de estado
 * y las consultas por cliente, estilista y periodo de tiempo.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CitaRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Cita. */
    private final CitaController citaController;

    /**
     * Constructor que inyecta el {@link CitaController} necesario para manejar las peticiones.
     *
     * @param citaController El controlador de la capa de presentación.
     */
    public CitaRouter(CitaController citaController) {
        this.citaController = citaController;
    }

    /**
     * Registra todos los endpoints de gestión, consulta y flujo de estados de la entidad Cita.
     * <p>
     * <b>Rutas de Flujo/Estado:</b>
     * <ul>
     * <li>GET /api/citas/pendientes: Obtener citas pendientes.</li>
     * <li>PUT /api/citas/{id}/aprobar: Aprobar una cita.</li>
     * <li>PUT /api/citas/{id}/rechazar: Rechazar una cita.</li>
     * <li>PUT /api/citas/{id}/completar: Marcar cita como completada.</li>
     * <li>PUT /api/citas/{id}/cancelar: Cancelar una cita.</li>
     * </ul>
     * <p>
     * <b>Rutas CRUD y de Consulta:</b>
     * <ul>
     * <li>GET /api/citas: Obtener todas las citas (filtrable por query params).</li>
     * <li>POST /api/citas: Crear una nueva cita.</li>
     * <li>GET /api/citas/{id}: Obtener cita por ID.</li>
     * <li>PUT /api/citas/{id}: Actualizar detalles de la cita.</li>
     * <li>GET /api/citas/cliente/{id}: Citas por ID de cliente.</li>
     * <li>GET /api/citas/estilista/{id}: Citas por ID de estilista.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        // --- Flujo de aprobación y gestión de estado ---
        app.get("/api/citas/pendientes", citaController::getCitasPendientes);
        app.put("/api/citas/{id}/aprobar", citaController::aprobarCita);
        app.put("/api/citas/{id}/rechazar", citaController::rechazarCita);
        app.put("/api/citas/{id}/completar", citaController::completarCita);
        app.put("/api/citas/{id}/cancelar", citaController::cancelarCita);

        // --- Rutas CRUD y de consulta ---
        app.get("/api/citas", citaController::getAll);
        app.post("/api/citas", citaController::create);
        app.get("/api/citas/{id}", citaController::getById);
        app.put("/api/citas/{id}", citaController::update);

        // --- Rutas de consulta específicas ---
        app.get("/api/citas/cliente/{id}", citaController::getByCliente);
        app.get("/api/citas/estilista/{id}", citaController::getByEstilista);

        // --- Rutas de consulta por fecha ---
        app.get("/api/citas/semana/{semana}/{year}", citaController::getByWeek);
        app.get("/api/citas/mes/{mes}/{year}", citaController::getByMonth);
        app.get("/api/citas/year/{year}", citaController::getByYear);
    }
}