# Ludus Tracker

**Ludus** es una aplicación web diseñada para coleccionistas de videojuegos que buscan organizar su "backlog" (juegos pendientes), realizar un seguimiento de sus logros y gestionar su tiempo de juego de manera eficiente.

---

## Características (Requerimientos Funcionales)
* **Gestión de Inventario:** Catálogo visual con portadas y descripciones.
* **Favoritos:** Marcado de juegos destacados para acceso rápido.
* **Métricas de Usuario:** Registro de tiempo jugado y sistema de calificación (1-5 estrellas).
* **Ordenamiento Dinámico:** Filtros por tiempo, calificación y estado del juego.

## Tecnologías y Diseño de Software
Este proyecto esta construido siguiendo estándares de **Ingeniería de Software**:
* **Lenguaje:** Java 17
* **Framework:** Spring Boot 4.0.3
* **Base de Datos:** H2 (In-memory database para desarrollo rápido)
* **Frontend:** Thymeleaf + Bootstrap 5
* **Arquitectura:** N-Capas (Controller, Service, Repository, Entity).
* **Patrones de Diseño:** * **Strategy:** Para el motor de ordenamiento personalizado.
    * **Repository:** Para la abstracción de la persistencia de datos.

## Gestión de Configuración (V&V)
Para ejecutar este proyecto localmente:
1. Clona el repositorio.
2. Asegúrate de tener instalado el JDK 17 o superior.
3. Ejecuta el comando: 
4. Abre tu navegador en: `http://localhost:8081/biblioteca`
---
## Diagrama de Clases
<img width="827" height="943" alt="image" src="https://github.com/user-attachments/assets/b550f964-e2c5-4eff-bc70-76f27412c149" />


codigo del diagrama:
classDiagram
    class JpaRepository
        <<interface>> JpaRepository
    class IOrderingStrategy
        <<interface>> IOrderingStrategy

    paRepository <|-- JuegoRepository : extends
    JuegoRepository --o JuegoService : aggregation
    IOrderingStrategy <|.. OrdenPorTiempo : implements
    IOrderingStrategy <|.. OrdenPorCalificacion : implements
    IOrderingStrategy --o JuegoService : aggregation (Strategy)
    JuegoService --o JuegoController : composition

   class Juego {
       -id : Long
       -titulo : String
       -descripcion : String
       -portadaUrl : String
       -horasJugadas : double
       -calificacion : double
       -esFavorito : boolean
       -estado : EstadoJuego
       +getters()
       +setters()
   }

   class JuegoRepository {
       <<interface>>
   }

   class JuegoService {
       -JuegoRepository repository
       -IOrderingStrategy strategy
       +setStrategy(IOrderingStrategy s)
       +obtenerBibliotecaOrdenada() List~Juego~
       +guardarJuego(Juego j) void
   }

   class IOrderingStrategy {
           <<interface>>
           +ordenar (List~Juego~ lista) List~Juego~
       }
   
   class JuegoController {
           -JuegoService service
           +getLista(String criterio)
           +postFavorito(Long id)
   }
   
   class OrdenPorTiempo { +ordenar() }
       class OrdenPorCalificacion { +ordenar() }
   
   class EstadoJuego {
           <<enumeration>>
           BACKLOG
           JUGANDO
           COMPLETADO
           ABANDONADO
       }
   
   class main {
   
   }
---
**Desarrollado por:** Natalia Loeza  
