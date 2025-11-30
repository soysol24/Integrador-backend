package org.pi.Services;

import org.pi.Models.Cita;
import org.pi.Models.Notificacion;
import org.pi.Repositories.CitaRepository;
import org.pi.Repositories.UsuarioRepository;
import org.pi.dto.CitaDTO;
import org.pi.dto.RespuestaFormularioDTO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Servicio de lógica de negocio encargado de gestionar las operaciones y el ciclo de vida
 * de las {@link Cita}s.
 * Esta capa maneja validaciones, coordinación de múltiples repositorios (persistencia)
 * y la emisión de notificaciones relacionadas con el estado de las citas.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class CitaService {

    /** Repositorio de la entidad Cita. */
    private final CitaRepository citaRepository;
    /** Servicio de lógica para la creación de notificaciones. */
    private final NotificacionService notificacionService;
    /** Repositorio de la entidad Usuario (utilizado para buscar receptores de notificaciones). */
    private final UsuarioRepository usuarioRepository;
    /** Lista de estados válidos que puede tener una cita. */
    private final List<String> ESTADOS_VALIDOS = Arrays.asList("PENDIENTE", "APROBADA", "RECHAZADA", "COMPLETADA", "CANCELADA", "NO_ASISTIO");

    /**
     * Constructor que inyecta las dependencias necesarias.
     *
     * @param citaRepository El {@link CitaRepository} para la persistencia de citas.
     * @param notificacionService El {@link NotificacionService} para la gestión de alertas.
     * @param usuarioRepository El {@link UsuarioRepository} para la búsqueda de usuarios.
     */
    public CitaService(CitaRepository citaRepository, NotificacionService notificacionService, UsuarioRepository usuarioRepository) {
        this.citaRepository = citaRepository;
        this.notificacionService = notificacionService;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Recupera todas las citas del sistema, permitiendo filtrar por estado y/o fecha.
     *
     * @param estado Estado de la cita a filtrar (puede ser nulo).
     * @param fecha Fecha de la cita a filtrar (puede ser nulo).
     * @return Una {@link List} de objetos {@link CitaDTO} que cumplen con los criterios.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<CitaDTO> findAll(String estado, String fecha) throws SQLException {
        return citaRepository.findAll(estado, fecha);
    }

    /**
     * Busca una cita específica por su identificador único.
     *
     * @param id El ID de la cita a buscar.
     * @return El objeto {@link CitaDTO} si se encuentra, o {@code null}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public CitaDTO findById(int id) throws SQLException {
        return citaRepository.findById(id);
    }

    /**
     * Busca todas las citas asociadas a un cliente específico.
     *
     * @param idCliente El ID del cliente.
     * @return Una {@link List} de objetos {@link CitaDTO} del cliente.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<CitaDTO> findByCliente(int idCliente) throws SQLException {
        return citaRepository.findByCliente(idCliente);
    }

    /**
     * Busca todas las citas asociadas a un estilista específico.
     *
     * @param idEstilista El ID del estilista.
     * @return Una {@link List} de objetos {@link CitaDTO} del estilista.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<CitaDTO> findByEstilista(int idEstilista) throws SQLException {
        return citaRepository.findByEstilista(idEstilista);
    }

    /**
     * Recupera todas las citas que están actualmente en estado "PENDIENTE".
     *
     * @return Una {@link List} de objetos {@link CitaDTO} pendientes.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public List<CitaDTO> getCitasPendientes() throws SQLException {
        return citaRepository.findByEstado("PENDIENTE");
    }

    /**
     * Busca citas por número de semana y año, aplicando validación de entrada.
     *
     * @param semana El número de la semana (1-53).
     * @param anio El año (debe ser posterior a 2000).
     * @return Una {@link List} de objetos {@link CitaDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     * @throws IllegalArgumentException Si la semana o el año son inválidos.
     */
    public List<CitaDTO> findByWeek(int semana, int anio) throws SQLException {
        if (semana < 1 || semana > 53 || anio < 2000) {
            throw new IllegalArgumentException("Semana o año inválido.");
        }
        return citaRepository.findByWeek(semana, anio);
    }

    /**
     * Busca citas por mes y año, aplicando validación de entrada.
     *
     * @param mes El número del mes (1-12).
     * @param anio El año (debe ser posterior a 2000).
     * @return Una {@link List} de objetos {@link CitaDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     * @throws IllegalArgumentException Si el mes o el año son inválidos.
     */
    public List<CitaDTO> findByMonth(int mes, int anio) throws SQLException {
        if (mes < 1 || mes > 12 || anio < 2000) {
            throw new IllegalArgumentException("Mes o año inválido.");
        }
        return citaRepository.findByMonth(mes, anio);
    }

    /**
     * Busca citas por año, aplicando validación de entrada.
     *
     * @param anio El año (debe ser posterior a 2000).
     * @return Una {@link List} de objetos {@link CitaDTO}.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     * @throws IllegalArgumentException Si el año es inválido.
     */
    public List<CitaDTO> findByYear(int anio) throws SQLException {
        if (anio < 2000) {
            throw new IllegalArgumentException("Año inválido.");
        }
        return citaRepository.findByYear(anio);
    }

    /**
     * Crea una nueva cita, aplicando varias reglas de negocio:
     * 1. La fecha de la cita no debe estar en el pasado.
     * 2. Debe tener al menos un servicio.
     * 3. El estilista debe estar disponible en la hora seleccionada.
     * 4. Guarda la cita con estado "PENDIENTE" en una transacción.
     * 5. Emite notificaciones a Administradores y al Estilista asignado.
     *
     * @param cita El objeto {@link Cita} con los datos de la reserva.
     * @param servicios La {@link List} de IDs de servicios asociados.
     * @param respuestas La {@link List} de respuestas del formulario.
     * @return El objeto {@link Cita} creado con el ID.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     * @throws IllegalArgumentException Si la cita falla alguna validación de negocio.
     */
    public Cita create(Cita cita, List<Integer> servicios, List<RespuestaFormularioDTO> respuestas) throws SQLException, IllegalArgumentException {
        // Validación 1: Fecha en el pasado
        if (cita.getFechaHoraCita().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se puede agendar una cita en el pasado.");
        }
        // Validación 2: Servicios
        if (servicios == null || servicios.isEmpty()) {
            throw new IllegalArgumentException("La cita debe tener al menos un servicio.");
        }

        // Validación 3: Disponibilidad del estilista
        boolean disponible = citaRepository.isEstilistaDisponible(cita.getIdEstilista(), cita.getFechaHoraCita());
        if (!disponible) {
            throw new IllegalArgumentException("El estilista no está disponible en la fecha y hora seleccionadas.");
        }

        // 4. Guardar la cita y obtener el ID
        cita.setEstadoCita("PENDIENTE");
        Cita citaCreada = citaRepository.save(cita, servicios, respuestas);

        // 5. Notificación a administradores y estilista
        List<Integer> idsParaNotificar = usuarioRepository.findAdminAndEstilistaIds(cita.getIdEstilista());
        for (Integer idUsuario : idsParaNotificar) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(idUsuario);
            notif.setTipo("CITA_PENDIENTE");
            notif.setTitulo("Nueva cita pendiente de aprobación");
            notif.setMensaje("El cliente ha solicitado una cita para el " + cita.getFechaHoraCita().toLocalDate());
            notif.setIdCita(citaCreada.getIdCita());
            notificacionService.crearNotificacion(notif);
        }

        return citaCreada;
    }

    /**
     * Actualiza los detalles de una cita existente (fecha/hora, estilista, notas), aplicando validaciones.
     * 1. Verifica la existencia de la cita.
     * 2. La nueva fecha no debe estar en el pasado.
     * 3. El estilista debe estar disponible en la nueva fecha/hora.
     *
     * @param id El ID de la cita a actualizar.
     * @param cita El objeto {@link Cita} con los nuevos datos.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     * @throws IllegalArgumentException Si la cita no existe o falla alguna validación.
     */
    public void update(int id, Cita cita) throws SQLException, IllegalArgumentException {
        CitaDTO existente = citaRepository.findById(id);
        if (existente == null) {
            throw new IllegalArgumentException("Cita con ID " + id + " no encontrada.");
        }
        if (cita.getFechaHoraCita().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de la cita no puede ser en el pasado.");
        }

        boolean disponible = citaRepository.isEstilistaDisponible(cita.getIdEstilista(), cita.getFechaHoraCita());
        if (!disponible) {
            throw new IllegalArgumentException("El estilista no está disponible en la nueva fecha y hora seleccionadas.");
        }

        cita.setIdCita(id);
        citaRepository.update(cita);
    }

    /**
     * Aprueba una cita pendiente, cambia su estado y notifica al cliente.
     *
     * @param idCita El ID de la cita a aprobar.
     * @param adminId El ID del usuario administrador que realiza la aprobación.
     * @return {@code true} si la operación fue exitosa, {@code false} si la cita no existe.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean aprobarCita(int idCita, int adminId) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }

        boolean success = citaRepository.aprobar(idCita, adminId);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_APROBADA");
            notif.setTitulo("¡Cita aprobada!");
            notif.setMensaje("Tu cita para el " + cita.getFechaHoraCita().toLocalDate() + " ha sido aprobada.");
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    /**
     * Rechaza una cita pendiente, cambia su estado y notifica al cliente con la razón.
     *
     * @param idCita El ID de la cita a rechazar.
     * @param razon La razón textual del rechazo.
     * @return {@code true} si la operación fue exitosa, {@code false} si la cita no existe.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean rechazarCita(int idCita, String razon) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }

        boolean success = citaRepository.rechazar(idCita, razon);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_RECHAZADA");
            notif.setTitulo("Cita no aprobada");
            notif.setMensaje("Tu cita no pudo ser aprobada. Razón: " + razon);
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    /**
     * Marca una cita como "COMPLETADA" y notifica al cliente para agradecer su visita.
     *
     * @param idCita El ID de la cita a completar.
     * @return {@code true} si la operación fue exitosa, {@code false} si la cita no existe.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean completarCita(int idCita) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }
        boolean success = citaRepository.completar(idCita);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_COMPLETADA");
            notif.setTitulo("¡Gracias por tu visita!");
            notif.setMensaje("Tu cita ha sido completada. ¡Esperamos verte pronto!");
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    /**
     * Cancela una cita, cambia su estado y notifica al cliente con la razón de la cancelación.
     *
     * @param idCita El ID de la cita a cancelar.
     * @param razon La razón textual de la cancelación.
     * @return {@code true} si la operación fue exitosa, {@code false} si la cita no existe.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean cancelarCita(int idCita, String razon) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }
        boolean success = citaRepository.cancelar(idCita, razon);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_CANCELADA");
            notif.setTitulo("Cita cancelada");
            notif.setMensaje("Tu cita ha sido cancelada. Razón: " + razon);
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    /**
     * Elimina permanentemente una cita de la base de datos.
     *
     * @param id El ID de la cita a eliminar.
     * @return {@code true} si la eliminación fue exitosa, {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error de acceso a la base de datos.
     */
    public boolean delete(int id) throws SQLException {
        return citaRepository.delete(id);
    }
}