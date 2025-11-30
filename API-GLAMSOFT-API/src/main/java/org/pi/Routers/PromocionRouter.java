package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.PromocionController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Promocion}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de promociones y la asociación de servicios a las mismas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PromocionRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Promocion. */
    private final PromocionController promocionController;

    /**
     * Constructor que inyecta el {@link PromocionController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public PromocionRouter(PromocionController controller) {
        this.promocionController = controller;
    }

    /**
     * Registra los endpoints CRUD y de gestión de servicios para la entidad Promocion.
     * <p>
     * <b>Rutas CRUD:</b>
     * <ul>
     * <li>GET /api/promociones: Obtener todas las promociones.</li>
     * <li>POST /api/promociones: Crear una nueva promoción.</li>
     * <li>GET /api/promociones/{id}: Obtener promoción por ID (incluye servicios y precios calculados).</li>
     * <li>PUT /api/promociones/{id}: Actualizar promoción por ID.</li>
     * <li>DELETE /api/promociones/{id}: Eliminar promoción por ID.</li>
     * </ul>
     * <b>Rutas de Servicios Asociados:</b>
     * <ul>
     * <li>GET /api/promociones/{id}/servicios: Obtener los servicios asociados a la promoción.</li>
     * <li>POST /api/promociones/{id}/servicios: Asociar un nuevo servicio a la promoción.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/promociones", promocionController::getAll);
        app.post("/api/promociones", promocionController::create);
        app.get("/api/promociones/{id}", promocionController::getById);
        app.put("/api/promociones/{id}", promocionController::update);
        app.delete("/api/promociones/{id}", promocionController::delete);

        app.get("/api/promociones/{id}/servicios", promocionController::getServiciosFromPromocion);
        app.post("/api/promociones/{id}/servicios", promocionController::addServicioToPromocion);
    }
}