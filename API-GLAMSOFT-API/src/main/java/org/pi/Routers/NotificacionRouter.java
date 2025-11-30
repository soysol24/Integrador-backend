package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.NotificacionController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Notificacion}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la consulta y gestión del estado de las notificaciones de los usuarios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class NotificacionRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Notificación. */
    private final NotificacionController notificacionController;

    /**
     * Constructor que inyecta el {@link NotificacionController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public NotificacionRouter(NotificacionController controller) {
        this.notificacionController = controller;
    }

    /**
     * Registra los endpoints de consulta y estado para la entidad Notificación.
     * <p>
     * <b>Rutas registradas:</b>
     * <ul>
     * <li>GET /api/usuarios/{idUsuario}/notificaciones: Obtener todas las notificaciones de un usuario.</li>
     * <li>PUT /api/notificaciones/{id}/marcar-leida: Marcar una notificación específica como leída.</li>
     * <li>GET /api/usuarios/{idUsuario}/notificaciones/no-leidas: Contar el total de notificaciones no leídas de un usuario.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/usuarios/{idUsuario}/notificaciones", notificacionController::getNotificacionesByUsuario);
        app.put("/api/notificaciones/{id}/marcar-leida", notificacionController::marcarComoLeida);
        app.get("/api/usuarios/{idUsuario}/notificaciones/no-leidas", notificacionController::contarNoLeidas);
    }
}