# Backend Tasks

Proyecto generado con **Spring Boot 3** (Java 17).  

---

## Docker Compose

1. Clonar el respositorio

```bash
git clone https://github.com/Vladox69/abtimediaback.git
cd abtimediaback
```

2. Levanta el proyecto con el comando:

```bash
docker compose up -d --build
```

`http://localhost:8080/`

---

## Funcionalidades

- **Autenticación** con Spring Security 6 para registro e inicio de sesión.
- **CRUD de tareas**
---

## Rutas

**auth**

`http://localhost:8080/auth/register` - `POST`
- Registro de usuarios

`http://localhost:8080/auth/login` - `POST`
- Inicio de sesión

**tasks**
Uso de Bearer Token para las siguientes rutas

`http://localhost:8080/tasks` - `POST`
- Crear una tarea

`http://localhost:8080/tasks/{id}` - `PUT`
- Actualizar una tarea

`http://localhost:8080/tasks/{id}` - `DELETE`
- Eliminar una tarea

`http://localhost:8080/tasks` - `GET`
- Obtener todas las tareas

`http://localhost:8080/tasks/user` - `GET`
- Obtener todas las tareas por usuario autenticado

---

## Tecnologías

- **Spring Boot** `3`
- **Java** `17`
- **H2**

---

## Estructura del proyecto

```
com.abitmedia/
    auth/                   #modulo de autenticacion
        controller/         #controlador de autenticacion
        model/              #modelos de autenticacion
            request/        #cuerpo de la solicitud
            response/       #respuesta de la solicitud
        service/            #interfaces de servicios
            impl/           #implementacion de interfaces
    config/                 #configuracion de spring security
    exception/              #excepciones globales
    model/                  #modelos globales
        response/           #respuestas globales
    task/                   #modulo de tareas
        controller/         #controlador de tareas
        exception/          #excepciones de tareas
        model/              #modelos de tareas
            dao/            #uso de jpa para tareas
            dto/            #datos de exposicion de tareas
                mapper/     #mapeo de tareas
                request/    #cuerpo de la solicitud
                response/   #respuesta de la solicitud
            entity/         #represetacion de tabla tareas
        service/            #interfaces de servicios
            impl/           #implementacion de interfaces
    user/                   #modulo de usuarios
        exception/          #excepciones de usuarios
        model/              #modelos de usuarios
            dao/            #uso de jpa para usuarios
            dto/            #datos de exposicion de usuarios
                mapper/     #mapeo de usuarios
            entity/         #represetacion de tabla usuarios
```

---

## Usuarios de prueba

- `vladimir@gmail.com` — **password123**  
- `marcelo@gmail.com` — **password123**  

---