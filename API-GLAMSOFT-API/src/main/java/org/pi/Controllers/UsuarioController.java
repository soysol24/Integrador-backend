package org.pi.Controllers;

import io.javalin.http.Context;
import org.pi.Models.Usuario;
import org.pi.Services.UsuarioService;
import com.password4j.Password;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Controlador HTTP encargado de manejar las peticiones web relacionadas con la autenticación
 * (registro y login) y la gestión de la entidad {@link Usuario}.
 * Esta capa aplica validaciones de formato, gestiona el hashing de contraseñas y la emisión de JWT.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class UsuarioController {

    /** Servicio de lógica de negocio para la gestión de usuarios. */
    private final UsuarioService usuarioService;

    /** Gestor de tokens para la emisión de JWT en el login. */
    private final TokenManager tokenManager;

    /** Patrón para la validación de formato de correo electrónico. */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");

    /**
     * Constructor que inyecta el servicio de usuarios y el gestor de tokens.
     *
     * @param usuarioService Instancia del {@link UsuarioService}.
     * @param tokenManager Instancia del {@link TokenManager}.
     */
    public UsuarioController(UsuarioService usuarioService, TokenManager tokenManager) {
        this.usuarioService = usuarioService;
        this.tokenManager = tokenManager;
    }

    /**
     * Maneja la petición POST para registrar un nuevo usuario.
     * <p>
     * <b>Validaciones:</b> Campos obligatorios, formato de email, longitud de contraseña.
     * <b>Lógica:</b> Verifica duplicados (email/teléfono), hashea la contraseña y asigna el rol por defecto (3 = Cliente).
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: datos de Usuario).
     */
    public void register(Context ctx) {
        try {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);

            // Validaciones de obligatoriedad
            if (usuario.getNombre() == null || usuario.getTelefono() == null || usuario.getEmail() == null || usuario.getPassword() == null) {
                errorResponse(ctx, 400, "Nombre, teléfono, email y contraseña son obligatorios.");
                return;
            }

            // Validaciones de formato y unicidad
            if (!EMAIL_PATTERN.matcher(usuario.getEmail()).matches()) {
                errorResponse(ctx, 400, "El formato del email no es válido.");
                return;
            }
            if (usuario.getPassword().length() < 8) {
                errorResponse(ctx, 400, "La contraseña debe tener al menos 8 caracteres.");
                return;
            }
            if (usuarioService.findUserByEmail(usuario.getEmail()) != null || usuarioService.findUserByTelefono(usuario.getTelefono()) != null) {
                errorResponse(ctx, 409, "El email o teléfono ya están registrados."); // 409 Conflict
                return;
            }

            // Hashing de contraseña (Lógica de seguridad)
            usuario.setPassword(Password.hash(usuario.getPassword()).withBcrypt().getResult());

            // Asignación de rol por defecto (3 = Cliente)
            if (usuario.getIdRol() == 0) {
                usuario.setIdRol(3);
            }

            Usuario usuarioCreado = usuarioService.saveUser(usuario);

            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuarioCreado.getIdUsuario());
            data.put("nombre", usuarioCreado.getNombre());
            data.put("telefono", usuarioCreado.getTelefono());
            data.put("email", usuarioCreado.getEmail());
            data.put("idRol", usuarioCreado.getIdRol());
            data.put("rol", usuarioCreado.getIdRol() == 1 ? "Admin" : (usuarioCreado.getIdRol() == 2 ? "Estilista" : "Cliente"));

            successResponse(ctx, 201, "Usuario registrado exitosamente", data);

        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición POST para iniciar sesión (login).
     * <p>
     * <b>Flujo:</b>
     * 1. Busca el usuario por email o teléfono.
     * 2. Verifica la contraseña hasheada.
     * 3. Emite un JWT si la autenticación es exitosa.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (body: credenciales).
     */
    public void login(Context ctx) {
        try {
            Map<String, String> credentials = ctx.bodyAsClass(Map.class);
            String telefono = credentials.get("telefono");
            String email = credentials.get("email");
            String password = credentials.get("password");

            Usuario userFromDB = null;

            // Búsqueda por email o teléfono
            if (telefono != null && !telefono.isEmpty()) {
                userFromDB = usuarioService.findUserByTelefono(telefono);
            } else if (email != null && !email.isEmpty()) {
                userFromDB = usuarioService.findUserByEmail(email);
            } else {
                errorResponse(ctx, 400, "Debes ingresar teléfono o email.");
                return;
            }

            if (userFromDB == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            // Verificación de contraseña hasheada (Lógica de seguridad)
            if (Password.check(password, userFromDB.getPassword()).withBcrypt()) {

                // Emisión de JWT
                String token = tokenManager.issueToken(String.valueOf(userFromDB.getIdUsuario()));

                // Preparación de datos de respuesta seguros
                Map<String, Object> usuarioData = new HashMap<>();
                usuarioData.put("idUsuario", userFromDB.getIdUsuario());
                usuarioData.put("nombre", userFromDB.getNombre());
                usuarioData.put("telefono", userFromDB.getTelefono());
                usuarioData.put("email", userFromDB.getEmail());
                usuarioData.put("idRol", userFromDB.getIdRol());
                usuarioData.put("rol", userFromDB.getIdRol() == 1 ? "Admin" : (userFromDB.getIdRol() == 2 ? "Estilista" : "Cliente"));

                Map<String, Object> data = new HashMap<>();
                data.put("token", token);
                data.put("usuario", usuarioData);

                successResponse(ctx, 200, "Login exitoso", data);
            } else {
                errorResponse(ctx, 401, "Contraseña incorrecta."); // 401 Unauthorized
            }
        } catch (Exception e) {
            e.printStackTrace();
            errorResponse(ctx, 500, "Error interno: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar un usuario por su ID.
     * Devuelve solo los campos no sensibles.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario usuario = usuarioService.findUserById(id);
            if (usuario == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuario.getIdUsuario());
            data.put("nombre", usuario.getNombre());
            data.put("email", usuario.getEmail());
            data.put("telefono", usuario.getTelefono());
            data.put("idRol", usuario.getIdRol());
            data.put("activo", usuario.isActivo());

            successResponse(ctx, 200, "Usuario encontrado", data);
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición GET para recuperar un usuario por su número de teléfono.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "telefono").
     */
    public void getByTelefono(Context ctx) {
        try {
            String telefono = ctx.pathParam("telefono");

            if (telefono == null || telefono.trim().isEmpty()) {
                errorResponse(ctx, 400, "El teléfono es obligatorio.");
                return;
            }

            Usuario usuario = usuarioService.findUserByTelefono(telefono);

            if (usuario == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            // Devolvemos solo datos seguros (sin contraseña)
            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuario.getIdUsuario());
            data.put("nombre", usuario.getNombre());
            data.put("email", usuario.getEmail());
            data.put("telefono", usuario.getTelefono());
            data.put("idRol", usuario.getIdRol());

            successResponse(ctx, 200, "Usuario encontrado", data);

        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error interno: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición PUT para actualizar la información de un usuario.
     * Permite la actualización segura de la contraseña (con hashing).
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id", body: campos a actualizar).
     */
    public void updateUser(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario dataToUpdate = ctx.bodyAsClass(Usuario.class);
            Usuario usuarioExistente = usuarioService.findUserById(id);

            if (usuarioExistente == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            // Actualización de campos
            if (dataToUpdate.getNombre() != null) usuarioExistente.setNombre(dataToUpdate.getNombre());
            if (dataToUpdate.getEmail() != null) usuarioExistente.setEmail(dataToUpdate.getEmail());
            if (dataToUpdate.getTelefono() != null) usuarioExistente.setTelefono(dataToUpdate.getTelefono());

            // Actualización segura de contraseña
            if (dataToUpdate.getPassword() != null && !dataToUpdate.getPassword().trim().isEmpty()) {
                String hashedPassword = Password.hash(dataToUpdate.getPassword()).withBcrypt().getResult();
                usuarioExistente.setPassword(hashedPassword);
            }

            if (dataToUpdate.getIdRol() != 0) usuarioExistente.setIdRol(dataToUpdate.getIdRol());

            if (usuarioService.updateUser(usuarioExistente)) {
                successResponse(ctx, 200, "Usuario actualizado", usuarioExistente);
            } else {
                errorResponse(ctx, 500, "Error al actualizar.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
        }
    }

    /**
     * Maneja la petición DELETE para desactivar (soft delete) un usuario.
     *
     * @param ctx El contexto de la petición HTTP de Javalin (pathParam "id").
     */
    public void deleteUser(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (usuarioService.deleteUser(id)) {
                successResponse(ctx, 200, "Usuario eliminado", null);
            } else {
                errorResponse(ctx, 404, "No se pudo eliminar o no existe.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
        }
    }

    // --- Métodos de ayuda ---

    /**
     * Envía una respuesta HTTP de éxito con el código de estado especificado y los datos.
     */
    private void successResponse(Context ctx, int statusCode, String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        if (data != null) {
            response.put("data", data);
        }
        ctx.status(statusCode).json(response);
    }

    /**
     * Envía una respuesta HTTP de error con el código de estado y el mensaje especificados.
     */
    private void errorResponse(Context ctx, int statusCode, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        ctx.status(statusCode).json(response);
    }
}