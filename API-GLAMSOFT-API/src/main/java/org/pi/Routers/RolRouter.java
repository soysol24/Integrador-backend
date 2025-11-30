package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.RolController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Rol}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de los roles de usuario al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class RolRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Rol. */
    private final RolController rolController;

    /**
     * Constructor que inyecta el {@link RolController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public RolRouter(RolController controller) {
        this.rolController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Rol.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/roles: Obtener todos los roles.</li>
     * <li>POST /api/roles: Crear un nuevo rol.</li>
     * <li>GET /api/roles/{id}: Obtener rol por ID.</li>
     * <li>PUT /api/roles/{id}: Actualizar rol por ID.</li>
     * <li>DELETE /api/roles/{id}: Eliminar (soft delete) rol por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/roles", rolController::getAll);
        app.post("/api/roles", rolController::create);
        app.get("/api/roles/{id}", rolController::getById);
        app.put("/api/roles/{id}", rolController::update);
        app.delete("/api/roles/{id}", rolController::delete);
    }
}