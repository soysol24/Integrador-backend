package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.PortafolioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Portafolio}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la gestión de las entradas del portafolio de los estilistas al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class PortafolioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Portafolio. */
    private final PortafolioController portafolioController;

    /**
     * Constructor que inyecta el {@link PortafolioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public PortafolioRouter(PortafolioController controller) {
        this.portafolioController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Portafolio.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/portafolio: Obtener todas las entradas del portafolio.</li>
     * <li>POST /api/portafolio: Crear una nueva entrada de portafolio.</li>
     * <li>GET /api/portafolio/{id}: Obtener entrada por ID.</li>
     * <li>PUT /api/portafolio/{id}: Actualizar entrada por ID.</li>
     * <li>DELETE /api/portafolio/{id}: Eliminar entrada por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/portafolio", portafolioController::getAll);
        app.post("/api/portafolio", portafolioController::create);
        app.get("/api/portafolio/{id}", portafolioController::getById);
        app.put("/api/portafolio/{id}", portafolioController::update);
        app.delete("/api/portafolio/{id}", portafolioController::delete);
    }
}