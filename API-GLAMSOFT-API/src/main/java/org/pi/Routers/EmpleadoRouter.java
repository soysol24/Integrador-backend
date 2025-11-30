package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.EmpleadoController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Empleado}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de empleados al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EmpleadoRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Empleado. */
    private final EmpleadoController empleadoController;

    /**
     * Constructor que inyecta el {@link EmpleadoController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public EmpleadoRouter(EmpleadoController controller) {
        this.empleadoController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Empleado.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/empleados: Obtener todos los empleados.</li>
     * <li>POST /api/empleados: Crear un nuevo empleado.</li>
     * <li>GET /api/empleados/{id}: Obtener empleado por ID.</li>
     * <li>PUT /api/empleados/{id}: Actualizar empleado por ID.</li>
     * <li>DELETE /api/empleados/{id}: Eliminar empleado por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/empleados", empleadoController::getAll);
        app.post("/api/empleados", empleadoController::create);
        app.get("/api/empleados/{id}", empleadoController::getById);
        app.put("/api/empleados/{id}", empleadoController::update);
        app.delete("/api/empleados/{id}", empleadoController::delete);
    }
}