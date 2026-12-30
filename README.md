# To-Do API

API REST para gestionar tareas utilizando Java 21 y Spring Boot.

## Cómo ejecutar

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La API funciona en http://localhost:8080.

## Endpoints

- GET /tareas: listar tareas.
- GET /tareas/{id}: ver una tarea.
- POST /tareas: crear una tarea.
- PATCH /tareas/{id}: actualizar una tarea.
- DELETE /tareas/{id}: eliminar una tarea.
- GET /tareas?hecha=true: filtrar tareas completadas.
- GET /tareas?hecha=false: filtrar tareas pendientes.

## Almacenamiento

Las tareas se guardan en memoria y se pierden al reiniciar la API.

React funciona en el puerto 5173.