# CRUD de Usuarios con Arquitectura Multicapa en Spring Boot

## 📖 Descripción

Este proyecto es un ejemplo sencillo de un CRUD (Create, Read, Update, Delete) desarrollado con **Java y Spring Boot** siguiendo el patrón de **Arquitectura Multicapa**.

El objetivo principal es servir como material de aprendizaje para estudiantes de **DAW**, **DAM** o cualquier persona que esté comenzando con el desarrollo backend y quiera comprender cómo se organiza una aplicación profesional en capas.

A lo largo del proyecto se muestra cómo separar responsabilidades utilizando:

* Controllers
* Services
* Repositories
* Entities
* DTOs
* Mappers

Esta separación facilita el mantenimiento, la escalabilidad y la comprensión del código.

---

# 🏗 Arquitectura del Proyecto

```text
src/main/java
│
├── controllers
│   └── UsuarioController
│
├── services
│   └── UsuarioService
│
├── repositories
│   └── UsuarioRepository
│
├── entities
│   └── Usuario
│
├── dtos
│   ├── UsuarioCreateDTO
│   ├── UsuarioUpdateDTO
│   └── UsuarioResponseDTO
│
├── mappers
│   └── UsuarioMapper
│
└── exceptions
    └── UsuarioNotFoundException
```

## Función de cada capa

### Entity

Representa la estructura de la tabla en la base de datos.

```java
@Entity
public class Usuario {
    ...
}
```

---

### Repository

Permite acceder a la base de datos utilizando Spring Data JPA.

```java
public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {
}
```

---

### Service

Contiene la lógica de negocio de la aplicación.

```java
public class UsuarioService {
    ...
}
```

---

### Controller

Expone los endpoints REST que consumirán los clientes.

```java
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    ...
}
```

---

### DTO

Permiten controlar qué datos entran y salen de la API.

Ejemplo:

* UsuarioCreateDTO → Crear usuarios
* UsuarioUpdateDTO → Actualizar usuarios
* UsuarioResponseDTO → Respuestas al cliente

---

### Mapper

Convierte entre entidades y DTOs.

```java
Usuario -> UsuarioResponseDTO
UsuarioCreateDTO -> Usuario
```

---

# 🚀 Tecnologías Utilizadas

* Java 21 (o la versión configurada en el proyecto)
* Spring Boot
* Spring Web
* Spring Data JPA
* Lombok
* Maven
* H2 Database / MySQL (según configuración)
* Postman (para pruebas)

---

# ⚙️ Requisitos Previos

Antes de ejecutar el proyecto necesitas tener instalado:

* JDK 21 (o la versión utilizada)
* Maven
* IntelliJ IDEA, Eclipse o VS Code
* Git

Comprobar instalación:

```bash
java -version
```

```bash
mvn -version
```

---

# 📥 Clonar el Proyecto

```bash
git clone https://github.com/AntoDevLive/Java-CRUD-Multicapa.git
```

---

# ▶️ Ejecutar el Proyecto

Desde IntelliJ IDEA:

1. Abrir el proyecto.
2. Esperar a que Maven descargue las dependencias.
3. Ejecutar la clase principal:

```java
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

---

O desde terminal:

```bash
mvn spring-boot:run
```

---

Si todo ha ido bien aparecerá algo similar a:

```text
Tomcat started on port: 8080
Started Application
```

---

# 🌐 Endpoints Disponibles

Base URL:

```text
http://localhost:8080/usuarios
```

---

## Crear Usuario

### POST

```http
POST /usuarios
```

Body:

```json
{
    "username": "juan",
    "email": "juan@gmail.com",
    "pass": "1234"
}
```

---

## Obtener Todos los Usuarios

### GET

```http
GET /usuarios
```

Respuesta:

```json
[
    {
        "id": 1,
        "username": "juan",
        "email": "juan@gmail.com"
    }
]
```

---

## Obtener Usuario por ID

### GET

```http
GET /usuarios/{id}
```

Ejemplo:

```http
GET /usuarios/1
```

---

## Actualizar Usuario

### PUT

```http
PUT /usuarios/{id}
```

Body:

```json
{
    "username": "Juan Actualizado",
    "email": "nuevo@gmail.com"
}
```

---

## Eliminar Usuario

### DELETE

```http
DELETE /usuarios/{id}
```

Ejemplo:

```http
DELETE /usuarios/1
```

---

# 🧪 Pruebas con Postman

Para probar la API:

1. Abrir Postman.
2. Crear una nueva petición.
3. Seleccionar el método HTTP adecuado.
4. Configurar:

```text
Body → raw → JSON
```

5. Añadir el cuerpo de la petición cuando corresponda.
6. Enviar la petición.

---

# 🎯 Objetivos Educativos

Este proyecto pretende enseñar:

* Qué es una arquitectura multicapa.
* Cómo se comunican Controller, Service y Repository.
* Cómo utilizar DTOs para desacoplar la API de las entidades.
* Cómo usar Mappers para transformar objetos.
* Cómo implementar un CRUD REST básico.
* Buenas prácticas iniciales con Spring Boot.

---

# 📚 Próximos Pasos

Una vez comprendido este proyecto, se recomienda avanzar hacia:

* Validaciones con Bean Validation
* Manejo global de excepciones
* Spring Security
* JWT
* Relaciones JPA (OneToMany, ManyToOne, ManyToMany)
* Paginación y filtros
* Testing con JUnit y Mockito
* Docker

---

# 🤝 Contribuciones

Si encuentras algún error o tienes alguna sugerencia para mejorar el contenido educativo del proyecto, puedes abrir un Issue o enviar un Pull Request.

---

# 📄 Licencia

Este proyecto tiene fines educativos y puede utilizarse libremente para aprender, practicar y enseñar arquitectura multicapa con Spring Boot.
