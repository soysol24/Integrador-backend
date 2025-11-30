package org.pi.Routers;

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.CategoriaController;

/**
 * Enrutador específico para la entidad {@link org.pi.Models.Categoria}.
 * Implementa el contrato {@link IRouter} para registrar todos los endpoints (rutas)
 * relacionados con las categorías de servicios al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CategoriaRouter implements IRouter {

    /** Controlador inyectado que maneja la lógica de las peticiones HTTP para Categoría. */
    private final CategoriaController categoriaController;

    /**
     * Constructor que inyecta el {@link CategoriaController} necesario para manejar las peticiones.
     *
     * @param controller El controlador de la capa de presentación.
     */
    public CategoriaRouter(CategoriaController controller) {
        this.categoriaController = controller;
    }

    /**
     * Registra los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Categoría.
     * <p>
     * Rutas registradas:
     * <ul>
     * <li>GET /api/categorias: Obtener todas las categorías.</li>
     * <li>POST /api/categorias: Crear una nueva categoría.</li>
     * <li>GET /api/categorias/{id}: Obtener categoría por ID.</li>
     * <li>PUT /api/categorias/{id}: Actualizar categoría por ID.</li>
     * <li>DELETE /api/categorias/{id}: Eliminar (soft delete) categoría por ID.</li>
     * </ul>
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    @Override
    public void register(Javalin app) {
        app.get("/api/categorias", categoriaController::getAll);
        app.post("/api/categorias", categoriaController::create);
        app.get("/api/categorias/{id}", categoriaController::getById);
        app.put("/api/categorias/{id}", categoriaController::update);
        app.delete("/api/categorias/{id}", categoriaController::delete);
    }
}