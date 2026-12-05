# Ludus Tracker

Aplicación web desarrollada con **Spring Boot** para gestionar, organizar y dar seguimiento a una biblioteca personal de videojuegos. Permite registrar títulos, llevar el control de horas jugadas, asignar calificaciones, marcar favoritos, filtrar por estado y ordenar dinámicamente el catálogo aplicando patrones de diseño orientados a objetos.

---

## Funcionalidades Principales

* **Gestión CRUD Completa:** Registro, edición, consulta y eliminación de videojuegos (`BACKLOG`, `JUGANDO`, `COMPLETADO`, `ABANDONADO`).
* **Ordenamiento Dinámico (Patrón Strategy):** Reorganización instantánea de la biblioteca por **Favoritos**, **Calificación (0–10)** o **Horas jugadas** sin alterar la persistencia.
* **Búsqueda y Filtrado:** Consulta en tiempo real por coincidencia de título y filtrado por estado de progreso.
* **Autocompletado de Portadas:** Integración mediante `RestClient` (`/api/portada`) con la API pública de búsqueda de Steam para obtener y previsualizar automáticamente la portada oficial al escribir el nombre del juego.
* **Persistencia Local Embebida:** Almacenamiento en base de datos relacional **H2** en archivo local (`./data/ludusdb`) con consola de administración integrada (`/h2-console`).

---

## Arquitectura y Decisiones de Diseño

El sistema sigue una **arquitectura en capas** desacoplada bajo los principios de **Inversión de Control (IoC)** e **Inyección de Dependencias (DI)** de Spring:

```text
src/main/java/com/ludustracker/LudusTracker/
├── controllers/      # Capa de Presentación (Spring MVC + Thymeleaf + endpoint REST /api/portada)
├── service/          # Capa de Negocio (lógica stateless, validaciones HTTP y resolución de estrategias)
├── repositories/     # Capa de Acceso a Datos (Spring Data JPA)
└── model/            # Entidades de dominio (Juego, EstadoJuego) y Patrón Strategy (IOrderingStrategy)
