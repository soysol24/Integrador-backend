package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.EstilistaController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Estilista}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de estilistas, incluyendo la asignación de servicios y horarios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class EstilistaRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Estilista. */
    private final EstilistaController estilistaController;

    /**
     * Constructor que inyecta el {@link EstilistaController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public EstilistaRouter(EstilistaController controller) {
        this.estilistaController = controller;
    }

    /**
     * Registra los endpoints CRUD y de gestión de relaciones para la entidad Estilista.
     * <p>
     * <b>Rutas CRUD:</b>
     * <ul>
     * <li>GET /api/estilistas: Obtener todos los estilistas.</li>
     * <li>POST /api/estilistas: Crear un nuevo estilista.</li>
     * <li>GET /api/estilistas/{id}: Obtener estilista por ID.</li>
     * <li>PUT /api/estilistas/{id}: Actualizar estilista por ID.</li>
     * <li>DELETE /api/estilistas/{id}: Eliminar estilista por ID.</li>
     * </ul>
     * <b>Rutas de Relaciones/Asignación:</b>
     * <ul>
     * <li>GET /api/estilistas/servicios/{idServicio}: Buscar estilistas por servicio (Método estándar).</li>
     * <li>POST /api/estilistas/servicios/{idServicio}: Buscar estilistas por servicio (Alternativa/Legado).</li>
     * <li>POST /api/estilistas/servicios: Asignar un nuevo servicio a un estilista.</li>
     * <li>POST /api/estilistas/horarios: Asignar un nuevo horario a un estilista.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/estilistas", estilistaController::getAll);
        app.post("/api/estilistas", estilistaController::create);
        app.get("/api/estilistas/{id}", estilistaController::getById);
        app.put("/api/estilistas/{id}", estilistaController::update);
        app.delete("/api/estilistas/{id}", estilistaController::delete);

        // Ruta GET para encontrar estilistas por servicio (estándar)
        app.get("/api/estilistas/servicios/{idServicio}", estilistaController::getEstilistasByServicio);

        // Ruta POST para encontrar estilistas por servicio (legado/alternativa)
        app.post("/api/estilistas/servicio/{idServicio}", estilistaController::getEstilistasByServicio);
        app.post("/api/estilistas/servicios", estilistaController::createServicio);
        app.post("/api/estilistas/horarios", estilistaController::createHorario);

    }
}