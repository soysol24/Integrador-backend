package org.pi.Controllers;

import io.javalin.http.Context;
import java.sql.*;
import java.util.Map;

/**
 * Controlador encargado de manejar los endpoints de autenticación y autorización
 * (registro de nuevos usuarios y login).
 * Esta capa recibe las peticiones HTTP y utiliza el {@link TokenManager} para la seguridad.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class AuthController {

    /** Gestor de tokens responsable de crear y validar los tokens de sesión (JWT o similar). */
    private final TokenManager tokenManager;

    /**
     * Constructor que inyecta el Gestor de Tokens.
     *
     * @param tokenManager Instancia del {@link TokenManager}.
     */
    public AuthController(TokenManager tokenManager) {
        this.tokenManager = tokenManager;
    }

    /**
     * Maneja la petición POST de registro de un nuevo usuario (signup).
     * <p>
     * <b>Flujo:</b>
     * 1. Recibe credenciales (email, password).
     * 2. Llama a la lógica de guardado de usuario.
     * 3. Genera un token de sesión para el nuevo usuario.
     * 4. Responde con el ID del usuario y el token.
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void signup(Context ctx) {
        // Obtener datos del body
        Map<String, String> credentials = ctx.bodyAsClass(Map.class);
        String email = credentials.get("email");
        String password = credentials.get("password");

        // Crear usuario (simplificado)
        String userId = saveUser(email, password);

        // Generar token
        String token = tokenManager.issueToken(userId);

        // Enviar respuesta
        ctx.json(Map.of(
                "userId", userId,
                "token", token,
                "success", true
        ));
    }

    /**
     * Maneja la petición POST de inicio de sesión (login).
     * <p>
     * <b>Flujo:</b>
     * 1. Recibe credenciales (email, password).
     * 2. Valida las credenciales.
     * 3. Si son válidas, genera un token de sesión.
     * 4. Responde con el ID del usuario y el token.
     * 5. Si son inválidas, responde con estado 403 (Forbidden).
     *
     * @param ctx El contexto de la petición HTTP de Javalin.
     */
    public void login(Context ctx) {
        Map<String, String> credentials = ctx.bodyAsClass(Map.class);
        String email = credentials.get("email");
        String password = credentials.get("password");

        // Validar credenciales
        String userId = authenticate(email, password);

        if (userId != null) {
            String token = tokenManager.issueToken(userId);
            ctx.json(Map.of(
                    "userId", userId,
                    "token", token,
                    "success", true
            ));
        } else {
            ctx.status(403).json(Map.of(
                    "error", "Credenciales inválidas",
                    "success", false
            ));
        }
    }

    /**
     * Método auxiliar (simulado) para guardar la información del nuevo usuario en la base de datos.
     * En una aplicación real, llamaría al {@link org.pi.Services.UsuarioService}.
     *
     * @param email El correo electrónico del usuario.
     * @param password La contraseña (debería ser hasheada).
     * @return El ID generado para el nuevo usuario.
     */
    private String saveUser(String email, String password) {
        // Implementar lógica de guardado
        return "user-" + System.currentTimeMillis();
    }

    /**
     * Método auxiliar (simulado) para validar las credenciales contra la base de datos.
     * En una aplicación real, llamaría al {@link org.pi.Services.UsuarioService}.
     *
     * @param email El correo electrónico proporcionado.
     * @param password La contraseña proporcionada.
     * @return El ID del usuario si la autenticación es exitosa, o {@code null} si falla.
     */
    private String authenticate(String email, String password) {
        // Implementar lógica de autenticación
        return "user-123";
    }
}