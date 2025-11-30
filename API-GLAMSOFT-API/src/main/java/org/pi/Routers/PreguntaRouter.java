package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.PreguntaController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Pregunta}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de las preguntas de formularios asociadas a servicios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PreguntaRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Pregunta. */
    private final PreguntaController preguntaController;

    /**
     * Constructor que inyecta el {@link PreguntaController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public PreguntaRouter(PreguntaController controller) {
        this.preguntaController = controller;
    }

    /**
     * Registra los endpoints CRUD y de consulta específica para la entidad Pregunta.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/servicios/{idServicio}/preguntas: Obtener todas las preguntas activas de un servicio específico.</li>
     * <li>POST /api/preguntas: Crear una nueva pregunta.</li>
     * <li>PUT /api/preguntas/{id}: Actualizar una pregunta existente por ID.</li>
     * <li>DELETE /api/preguntas/{id}: Eliminar (soft delete) una pregunta por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/servicios/{idServicio}/preguntas", preguntaController::getPreguntasByServicio);
        app.post("/api/preguntas", preguntaController::create);
        app.put("/api/preguntas/{id}", preguntaController::update);
        app.delete("/api/preguntas/{id}", preguntaController::delete);
    }
}