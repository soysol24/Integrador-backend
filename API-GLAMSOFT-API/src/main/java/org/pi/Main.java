package org.pi;

import io.javalin.Javalin;
import io.javalin.http.NotFoundResponse;
import io.javalin.json.JavalinJackson;
import org.pi.Config.DBconfig;
import org.pi.Config.configModule;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.javalin.json.JavalinJackson;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase principal de la aplicación.
 * Es el punto de entrada para el backend de Javalin, encargado de inicializar la base de datos,
 * configurar el servidor web, registrar todos los módulos de enrutamiento y definir el manejo
 * global de errores.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que inicializa la aplicación.
     *
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        try {
            // Inicializa la conexión a la base de datos, comprobando que las credenciales sean válidas.
            DBconfig.getDataSource();
            System.out.println("Conexión a la Base de Datos establecida.");

            // Crea la instancia de Javalin y configura el motor web.
            Javalin app = Javalin.create(config -> {
                // Configuración de CORS y JSON
                config.bundledPlugins.enableCors(cors -> cors.addRule(it -> {
                    // Configura el mapeo de JSON para incluir soporte para tipos de fecha/hora de Java 8 (LocalDateTime, LocalDate, etc.)
                    config.jsonMapper(new JavalinJackson().updateMapper(mapper -> {
                        mapper.registerModule(new JavaTimeModule());
                    }));
                    // Permite el intercambio de credenciales y refleja el origen del cliente para CORS
                    it.reflectClientOrigin = true;
                    it.allowCredentials = true;
                }));
            });

            // 1. Registro de todos los módulos de enrutamiento
            // El módulo configModule se encarga de inyectar todas las dependencias (Services, Controllers)
            configModule.initCategoriaRouter().register(app);
            configModule.initCitaRouter().register(app);
            configModule.initComentarioRouter().register(app);
            configModule.initUsuarioRouter().register(app);
            configModule.initEmpleadoRouter().register(app);
            configModule.initEstilistaRouter().register(app);
            configModule.initFormularioRouter().register(app);
            configModule.initHorarioRouter().register(app);
            configModule.initPortafolioRouter().register(app);
            configModule.initPreguntaRouter().register(app);
            configModule.initPromocionRouter().register(app);
            configModule.initRolRouter().register(app);
            configModule.initServicioRouter().register(app);
            configModule.initValoracionRouter().register(app);
            configModule.initNotificacionRouter().register(app); // Middleware/Router de Notificaciones

            // 2. Endpoint de documentación o salud del servidor (Health Check)
            app.get("/api/docs", ctx -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "API de GlamSoft funcionando. Visita la documentación para más detalles.");
                ctx.status(200).json(response);
            });

            // 3. Manejo de errores globales

            // Captura de rutas no encontradas (404)
            app.exception(NotFoundResponse.class, (e, ctx) -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Recurso no encontrado: " + ctx.path());
                ctx.status(404).json(response);
            });

            // Captura de errores no controlados (500)
            app.exception(Exception.class, (e, ctx) -> {
                System.err.println("Error no capturado: " + e.getMessage()); // Log para depuración
                e.printStackTrace(); // Log para depuración
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Error interno del servidor: " + e.getClass().getSimpleName());
                ctx.status(500).json(response);
            });

            // 4. Iniciar el servidor en el puerto 7000
            app.start(7000);
            System.out.println("Servidor iniciado en http://localhost:7000");

        } catch (Exception e) {
            System.err.println("Ocurrió un error crítico durante el inicio de la aplicación:");
            e.printStackTrace();
        }
    }
} // Demo: push desde IntelliJ