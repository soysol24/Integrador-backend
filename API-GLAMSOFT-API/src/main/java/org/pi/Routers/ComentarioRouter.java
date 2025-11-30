package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.ComentarioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Comentario}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de comentarios y reseñas al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class ComentarioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Comentario. */
    private final ComentarioController comentarioController;

    /**
     * Constructor que inyecta el {@link ComentarioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public ComentarioRouter(ComentarioController controller) {
        this.comentarioController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) y de consulta específica para Comentario.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/comentarios: Obtener todos los comentarios.</li>
     * <li>POST /api/comentarios: Crear un nuevo comentario.</li>
     * <li>GET /api/comentarios/{id}: Obtener comentario por ID.</li>
     * <li>PUT /api/comentarios/{id}: Actualizar comentario por ID.</li>
     * <li>DELETE /api/comentarios/{id}: Eliminar (soft delete) comentario por ID.</li>
     * <li>GET /api/comentarios/cliente/{idCliente}: Obtener comentarios por ID de cliente.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/comentarios", comentarioController::getAll);
        app.post("/api/comentarios", comentarioController::create);
        app.get("/api/comentarios/{id}", comentarioController::getById);
        app.put("/api/comentarios/{id}", comentarioController::update);
        app.delete("/api/comentarios/{id}", comentarioController::delete);
        app.get("/api/comentarios/cliente/{idCliente}", comentarioController::getByCliente);
    }
}