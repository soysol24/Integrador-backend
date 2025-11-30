package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.ValoracionController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Valoracion}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de las valoraciones (calificaciones y reseñas post-cita)
 * al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ValoracionRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Valoración. */
    private final ValoracionController valoracionController;

    /**
     * Constructor que inyecta el {@link ValoracionController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public ValoracionRouter(ValoracionController controller) {
        this.valoracionController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Valoración.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/valoraciones: Obtener todas las valoraciones.</li>
     * <li>POST /api/valoraciones: Crear una nueva valoración.</li>
     * <li>GET /api/valoraciones/{id}: Obtener valoración por ID.</li>
     * <li>PUT /api/valoraciones/{id}: Actualizar valoración por ID.</li>
     * <li>DELETE /api/valoraciones/{id}: Eliminar valoración por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/valoraciones", valoracionController::getAll);
        app.post("/api/valoraciones", valoracionController::create);
        app.get("/api/valoraciones/{id}", valoracionController::getById);
        app.put("/api/valoraciones/{id}", valoracionController::update);
        app.delete("/api/valoraciones/{id}", valoracionController::delete);
    }
}