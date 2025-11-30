package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.ServicioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Servicio}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de servicios (precios, duración, descripción) al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ServicioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Servicio. */
    private final ServicioController servicioController;

    /**
     * Constructor que inyecta el {@link ServicioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public ServicioRouter(ServicioController controller) {
        this.servicioController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Servicio.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/servicios: Obtener todos los servicios (con posibles filtros).</li>
     * <li>POST /api/servicios: Crear un nuevo servicio.</li>
     * <li>GET /api/servicios/{id}: Obtener servicio por ID.</li>
     * <li>PUT /api/servicios/{id}: Actualizar servicio por ID.</li>
     * <li>DELETE /api/servicios/{id}: Eliminar (soft delete) servicio por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/servicios", servicioController::getAll);
        app.post("/api/servicios", servicioController::create);
        app.get("/api/servicios/{id}", servicioController::getById);
        app.put("/api/servicios/{id}", servicioController::update);
        app.delete("/api/servicios/{id}", servicioController::delete);
    }
}