package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.UsuarioController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Usuario}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con la autenticación (registro, login) y la gestión de usuarios.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class UsuarioRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Usuario. */
    private final UsuarioController usuarioController;

    /**
     * Constructor que inyecta el {@link UsuarioController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public UsuarioRouter(UsuarioController controller) {
        this.usuarioController = controller;
    }

    /**
     * Registra los endpoints de autenticación y gestión CRUD para la entidad Usuario.
     * <p>
     * <b>Rutas de Autenticación:</b>
     * <ul>
     * <li>POST /api/register: Crea un nuevo usuario en el sistema.</li>
     * <li>POST /api/login: Autentica un usuario y devuelve un token de acceso.</li>
     * </ul>
     * <b>Rutas de Gestión (CRUD):</b>
     * <ul>
     * <li>GET /api/usuarios/{id}: Obtener usuario por ID.</li>
     * <li>PUT /api/usuarios/{id}: Actualizar información del usuario.</li>
     * <li>DELETE /api/usuarios/{id}: Desactivar (soft delete) usuario.</li>
     * <li>GET /api/usuarios/telefono/{telefono}: Buscar usuario por teléfono.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        // Rutas de autenticación
        app.post("/api/register", usuarioController::register);
        app.post("/api/login", usuarioController::login);

        // Rutas para la gestión de usuarios (CRUD)
        app.get("/api/usuarios/{id}", usuarioController::getById);
        app.put("/api/usuarios/{id}", usuarioController::updateUser);
        app.delete("/api/usuarios/{id}", usuarioController::deleteUser);
        app.get("/api/usuarios/telefono/{telefono}", usuarioController::getByTelefono);
    }
}