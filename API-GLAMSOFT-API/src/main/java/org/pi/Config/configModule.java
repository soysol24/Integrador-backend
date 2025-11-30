package org.pi.Config;

import org.pi.Controllers.*;
import org.pi.Repositories.*;
import org.pi.Routers.*;
import org.pi.Services.*;
import org.pi.Controllers.TokenManager;

/**
 * Módulo de configuración estática responsable de inicializar y ensamblar todas las dependencias
 * de las diferentes capas de la aplicación (Repositories, Services, Controllers y Routers).
 * Este patrón se conoce como Inyección Manual de Dependencias (Dependency Injection) o Service Locator,
 * asegurando que cada componente tenga sus dependencias necesarias.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class configModule {

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Categoria}.
     *
     * @return El {@link CategoriaRouter} completamente configurado.
     */
    public static CategoriaRouter initCategoriaRouter() {
        return new CategoriaRouter(new CategoriaController(new CategoriaService(new CategoriaRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Cita}.
     * Requiere la inyección del {@link NotificacionService} y {@link UsuarioRepository} en la capa de servicio
     * debido a la lógica de negocio de creación y aprobación de citas.
     *
     * @return El {@link CitaRouter} completamente configurado.
     */
    public static CitaRouter initCitaRouter() {
        NotificacionRepository notificacionRepository = new NotificacionRepository();
        NotificacionService notificacionService = new NotificacionService(notificacionRepository);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        CitaRepository citaRepository = new CitaRepository();
        CitaService citaService = new CitaService(citaRepository, notificacionService, usuarioRepository);
        return new CitaRouter(new CitaController(citaService));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Comentario}.
     *
     * @return El {@link ComentarioRouter} completamente configurado.
     */
    public static ComentarioRouter initComentarioRouter() {
        return new ComentarioRouter(new ComentarioController(new ComentarioService(new ComentarioRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Empleado}.
     *
     * @return El {@link EmpleadoRouter} completamente configurado.
     */
    public static EmpleadoRouter initEmpleadoRouter() {
        return new EmpleadoRouter(new EmpleadoController(new EmpleadoService(new EmpleadoRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Estilista}.
     *
     * @return El {@link EstilistaRouter} completamente configurado.
     */
    public static EstilistaRouter initEstilistaRouter() {
        return new EstilistaRouter(new EstilistaController(new EstilistaService(new EstilistaRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Formulario}.
     *
     * @return El {@link FormularioRouter} completamente configurado.
     */
    public static FormularioRouter initFormularioRouter() {
        return new FormularioRouter(new FormularioController(new FormularioService(new FormularioRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Horario}.
     *
     * @return El {@link HorarioRouter} completamente configurado.
     */
    public static HorarioRouter initHorarioRouter() {
        return new HorarioRouter(new HorarioController(new HorarioService(new HorarioRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Portafolio}.
     *
     * @return El {@link PortafolioRouter} completamente configurado.
     */
    public static PortafolioRouter initPortafolioRouter() {
        return new PortafolioRouter(new PortafolioController(new PortafolioService(new PortafolioRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Pregunta}.
     *
     * @return El {@link PreguntaRouter} completamente configurado.
     */
    public static PreguntaRouter initPreguntaRouter() {
        return new PreguntaRouter(new PreguntaController(new PreguntaService(new PreguntaRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Promocion}.
     *
     * @return El {@link PromocionRouter} completamente configurado.
     */
    public static PromocionRouter initPromocionRouter() {
        return new PromocionRouter(new PromocionController(new PromocionService(new PromocionRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Rol}.
     *
     * @return El {@link RolRouter} completamente configurado.
     */
    public static RolRouter initRolRouter() {
        return new RolRouter(new RolController(new RolService(new RolRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Servicio}.
     *
     * @return El {@link ServicioRouter} completamente configurado.
     */
    public static ServicioRouter initServicioRouter() {
        return new ServicioRouter(new ServicioController(new ServicioService(new ServicioRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Usuario}.
     * Requiere la inyección del {@link TokenManager} en el controlador para la autenticación y seguridad.
     *
     * @return El {@link UsuarioRouter} completamente configurado.
     */
    public static UsuarioRouter initUsuarioRouter() {
        return new UsuarioRouter(new UsuarioController(new UsuarioService(new UsuarioRepository()), new TokenManager()));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Valoracion}.
     *
     * @return El {@link ValoracionRouter} completamente configurado.
     */
    public static ValoracionRouter initValoracionRouter() {
        return new ValoracionRouter(new ValoracionController(new ValoracionService(new ValoracionRepository())));
    }

    /**
     * Inicializa y ensambla el router, controlador y servicio para la gestión de {@link org.pi.Models.Notificacion}.
     *
     * @return El {@link NotificacionRouter} completamente configurado.
     */
    public static NotificacionRouter initNotificacionRouter() {
        return new NotificacionRouter(new NotificacionController(new NotificacionService(new NotificacionRepository())));
    }
}