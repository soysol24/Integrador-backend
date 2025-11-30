Descripción Técnica del Backend — API GLAMSOFT
Función Principal

API-GLAMSOFT-API es un backend para la gestión de un sistema de citas y administración de personal en un salón de belleza. Proporciona una API RESTful para manejar:

Gestión completa de citas (crear, aprobar, rechazar, completar)

Usuarios (clientes, estilistas, administradores)

Servicios ofrecidos

Reservaciones, promociones y valoraciones

Horarios y disponibilidad

--Arquitectura del Proyecto--

El sistema utiliza una arquitectura por capas:

Config

Configuración del sistema y conexión a BD (DBconfig)

Ensamblado manual de dependencias (configModule)

Models

Clases POJO que representan entidades del sistema (Cita, Usuario, Servicio, etc.).

DTO

Objetos usados para enviar/recibir datos de forma segura (CitaDTO, UsuarioDTO, etc.).

Repositories

Acceso a datos usando JDBC + SQL.
Ejemplo: CitaRepository, UsuarioRepository.

Services

Lógica de negocio: validaciones, reglas del sistema, cálculos y coordinación entre repositorios.
Ejemplo: CitaService, PromocionService.

Controllers

Reciben peticiones HTTP, validan entradas, llaman a los Services y devuelven respuestas JSON.

Routers

Mapean URLs a métodos específicos de los Controllers.

--Tecnologías Principales--

Javalin — Framework ligero para API REST

JDBC — Acceso a base de datos (MySQL/PostgreSQL)

HikariCP — Pool de conexiones

Jackson — Serialización JSON

password4j / JWT — Seguridad, hashing y autenticación

Dotenv — Variables de entorno

-- Flujo Básico de Petición (Ejemplo: Crear Cita)--

Cliente envía POST /api/citas.

El CitaRouter envía la solicitud al CitaController.

CitaController valida datos y llama a CitaService.

CitaService aplica reglas:

Fecha válida

Disponibilidad del estilista

Llama a CitaRepository para guardar la cita (transacción SQL).

Se envían notificaciones internas.

Respuesta JSON → 201 Created.

Si quieres, puedo hacer una versión más corta todavía, o agregarle emojis, badges, o una tabla de endpoints. ¿Quieres otra versión?