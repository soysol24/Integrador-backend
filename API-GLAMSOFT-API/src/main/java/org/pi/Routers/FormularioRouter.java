package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.FormularioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Formulario}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de formularios (plantillas de preguntas) al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class FormularioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Formulario. */
    private final FormularioController formularioController;

    /**
     * Constructor que inyecta el {@link FormularioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public FormularioRouter(FormularioController controller) {
        this.formularioController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Formulario.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/formularios: Obtener todos los formularios.</li>
     * <li>POST /api/formularios: Crear un nuevo formulario.</li>
     * <li>GET /api/formularios/{id}: Obtener formulario por ID.</li>
     * <li>PUT /api/formularios/{id}: Actualizar formulario por ID.</li>
     * <li>DELETE /api/formularios/{id}: Eliminar (soft delete) formulario por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/formularios", formularioController::getAll);
        app.post("/api/formularios", formularioController::create);
        app.get("/api/formularios/{id}", formularioController::getById);
        app.put("/api/formularios/{id}", formularioController::update);
        app.delete("/api/formularios/{id}", formularioController::delete);
    }
}