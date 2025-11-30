package org.pi.Config;

import io.javalin.Javalin;

/**
 * Interfaz funcional que define el contrato para todos los módulos de enrutamiento (Routers)
 * dentro de la aplicación Javalin.
 *
 * Su propósito es centralizar la lógica de registro de endpoints (rutas) de una entidad
 * específica (e.g., Citas, Usuarios) al servidor principal de Javalin.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
@FunctionalInterface
public interface IRouter {

    /**
     * Registra las rutas de la entidad específica en la instancia de la aplicación Javalin.
     *
     * @param app La instancia principal de la aplicación {@link Javalin} donde se registrarán las rutas.
     */
    void register(Javalin app);
}