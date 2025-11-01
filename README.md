# ✅ API de Gestión de Tareas - Spring Boot + JPA + PostgreSQL

## 📘 Descripción
Esta API REST permite gestionar **usuarios** y sus **tareas**, aplicando conceptos esenciales de backend con **Spring Boot**, **Spring Data JPA** y **MySQL**.  
Cada usuario puede crear, listar, actualizar y eliminar sus propias tareas.  
El objetivo del proyecto es **practicar persistencia de datos**, relaciones entre entidades y arquitectura en capas (Controller → Service → Repository).

---

## 🧱 Tecnologías utilizadas
- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA (Hibernate)**
- **PostgreSQL**
- **Lombok**
- **Spring Validation**
- **Maven**


---

## 🧩 Entidades principales

## 👤 Usuario

| Campo  | Tipo        | Descripción               |
| ------ | ----------- | ------------------------- |
| id     | Long        | Identificador único       |
| nombre | String      | Nombre del usuario        |
| email  | String      | Correo electrónico único  |
| tareas | List<Tarea> | Lista de tareas asociadas |

## 🗂️ Tarea

| Campo       | Tipo    | Descripción              |
| ----------- | ------- | ------------------------ |
| id          | Long    | Identificador único      |
| titulo      | String  | Título de la tarea       |
| descripcion | String  | Descripción opcional     |
| completada  | boolean | Estado de la tarea       |
| usuario     | Usuario | Usuario al que pertenece |

## 📡 Endpoints disponibles

#### 👤 Usuarios

|  Método  | Endpoint             | Descripción               |
| :------: | :------------------- | :------------------------ |
|   `GET`  | `/api/usuarios`      | Listar todos los usuarios |
|   `GET`  | `/api/usuarios/{id}` | Obtener un usuario por ID |
|  `POST`  | `/api/usuarios`      | Crear un nuevo usuario    |
| `DELETE` | `/api/usuarios/{id}` | Eliminar un usuario       |

#### 🗂️ Tareas

|  Método  | Endpoint                          | Descripción                     |
| :------: | :-------------------------------- | :------------------------------ |
|   `GET`  | `/api/tareas/usuario/{usuarioId}` | Listar tareas de un usuario     |
|  `POST`  | `/api/tareas/usuario/{usuarioId}` | Crear una tarea para un usuario |
|   `PUT`  | `/api/tareas/{id}`                | Actualizar una tarea            |
| `DELETE` | `/api/tareas/{id}`                | Eliminar una tarea              |

## 🧠 Ejemplos (JSON)

#### ➕ Crear un usuario

POST → /api/usuarios

{
  "nombre": "Kenin García",
  "email": "ejemplo@mail.com"
}

#### ➕ Crear una tarea

`POST → /api/tareas/usuario/1 `

{
  "titulo": "Aprender JPA",
  "descripcion": "Repasar relaciones y anotaciones"
}

#### ✅ Actualizar tarea

PUT → /api/tareas/1

{
  "titulo": "Aprender Spring Data JPA",
  "descripcion": "Práctica con relaciones OneToMany",
  "completada": true
}
 
## 💡 Mejoras futuras

- 🔐 Autenticación con Spring Security + JWT.

- 📑 Documentación con Swagger (OpenAPI).

- 🧪 Pruebas unitarias con JUnit + MockMvc.

- 🐳 Contenerización con Docker Compose.

## 👨‍💻 Autor

Kenin García
Desarrollador Backend en formación | Java • Spring Boot • SQL
📍 Perú
- 🔗  [LinkedIn](www.linkedin.com/in/kenin-garcia "Heading link")
- 🔗 [GitHub](https://github.com/keningarcia "Heading link")

## 🏁 Estado del proyecto

✅ Versión actual: 1.0
🚧 Próximo paso: Autenticación con Spring Security + JWT
