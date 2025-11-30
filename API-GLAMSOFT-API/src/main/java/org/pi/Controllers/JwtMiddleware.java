package org.pi.Controllers;

import io.javalin.http.Context;
import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import java.util.Map;

/**
 * Middleware de seguridad encargado de la validación de tokens de acceso (JWT).
 * Se integra en el pipeline de peticiones de Javalin mediante el método {@link #apply(Javalin)}
 * para interceptar y verificar la autenticación antes de procesar rutas protegidas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class JwtMiddleware {

    /** Gestor de tokens responsable de la creación y validación de tokens. */
    private final TokenManager tokenManager;

    /**
     * Constructor que inyecta la dependencia del Gestor de Tokens.
     *
     * @param tokenManager Instancia del {@link TokenManager} para la validación de seguridad.
     */
    public JwtMiddleware(TokenManager tokenManager) {
        this.tokenManager = tokenManager;
    }

    /**
     * Aplica el middleware a la instancia de la aplicación Javalin,
     * registrando el método {@link #validateJwt(Context)} para que se ejecute
     * antes de ciertas rutas protegidas.
     *
     * @param app La instancia principal de la aplicación {@link Javalin}.
     */
    public void apply(Javalin app) {
        // Rutas que requieren autenticación.
        // Las peticiones a /api/protected/* y /materias serán interceptadas.
        app.before("/api/protected/*", this::validateJwt);
        app.before("/materias", this::validateJwt);
    }

    /**
     * Intercepta la petición para validar la presencia y validez del token JWT.
     * <p>
     * <b>Flujo:</b>
     * 1. Verifica el header 'Authorization' (debe comenzar con 'Bearer ').
     * 2. Verifica el header 'idUser'.
     * 3. Extrae el token y llama a {@link TokenManager#validarToken(String, String)}.
     * 4. Si la validación falla, lanza {@link UnauthorizedResponse} (401 o 403).
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     * @throws UnauthorizedResponse Si la autenticación falla por falta de headers o token inválido.
     */
    private void validateJwt(Context ctx) {
        String authHeader = ctx.header("Authorization");
        String idUser = ctx.header("idUser");

        // Verificar que existan los headers
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedResponse("Authorization header faltante o inválido");
        }

        if (idUser == null) {
            throw new UnauthorizedResponse("id_User header requerido");
        }

        // Extraer el token (quitando "Bearer ")
        String token = authHeader.substring(7);

        // Validar el token
        try {
            if (!tokenManager.validarToken(token,idUser)) {
                // Si el token es inválido, lanzamos una excepción, capturando el error en el catch
                ctx.status(403).json(Map.of(
                        "error", "Token inválido o expirado"
                ));
                throw new Exception("Token inválido o expirado");
            }
            // Si el token es válido, el método termina y la solicitud avanza al manejador de ruta.
        } catch (Exception e) {
            // Este catch maneja la excepción de validación interna o errores genéricos
            ctx.status(401).json(Map.of(
                    "error", "Error al validar el token"
            ));
        }

        // Si el estado fue modificado a 401 o 403, forzamos una UnauthorizedResponse
        // para asegurar que el manejador de excepciones global (si existe) lo capture.
        int status = ctx.statusCode();
        if (status == 401 || status == 403) {
            throw new UnauthorizedResponse("Error: " + ctx.result());
        }
    }

    /**
     * Manejador de excepciones genérico para errores de autenticación no autorizados.
     * Formatea la respuesta para el cliente.
     *
     * @param e La excepción {@link UnauthorizedResponse} capturada.
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void noAutorizo(UnauthorizedResponse  e, Context ctx){
        ctx.status(401).json(Map.of("error", "Acceso no autorizado: "+e.getMessage()));
    }
}