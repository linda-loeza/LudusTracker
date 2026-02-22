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
**Desarrollado por:** Natalia Loeza  
