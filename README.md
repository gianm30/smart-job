# Smart Job – Evaluación Técnica  
API REST para registro de usuarios con validación, manejo uniforme de errores y persistencia en memoria.
Desarrollado con arquitectura hexagonal.
---

## Requisitos previos

- Java 25  
- Maven 3.9+  
- Spring Boot 3.5.7  
- IntelliJ IDEA (opcional)

---

## Cómo ejecutar

### Usando Maven  
```bash
./mvnw clean spring-boot:run
```

La aplicación iniciará en:  
```
http://localhost:8080
```

---

## Formato de respuesta estándar

Todas las respuestas usan siempre este formato:

### Éxito en Objetos
```json
{
  "data": {},
  "errors": []
}
```

### Éxito en Listas
```json
{
  "data": [],
  "errors": []
}
```

### Error  
```json
{
  "data": null,
  "errors": [
    { "message": "Descripción del error 1" },
    { "message": "Descripción del error 2" }
  ]
}
```

Pueden existir varios errores simultáneos.

---

## Endpoints

### Registrar usuario  
**POST** `/api/v1/user`

### Request
```json
{
  "name": "Juan Rodriguez",
  "email": "juan@rodriguez.org",
  "password": "Hunter2",
  "phones": [
    {
      "number": "1234567",
      "citycode": "1",
      "contrycode": "57"
    }
  ]
}
```

### Respuesta exitosa (201)
```json
{
  "data": {
    "id": "uuid-o-jwt",
    "created": "2025-11-09T12:34:56Z",
    "modified": "2025-11-09T12:34:56Z",
    "last_login": "2025-11-09T12:34:56Z",
    "token": "jwt-o-uuid",
    "isactive": true
  },
  "errors": []
}
```

### Errores comunes

Correo duplicado:
```json
{
  "data": null,
  "errors": [{ "message": "El correo ya registrado" }]
}
```

Errores en los campos de la solicitud (request):
```json
{
  "data": null,
  "errors": [{ "message": "Solicitud incorrecta" }]
}
```

Contraseña inválida:
```json
{
  "data": null,
  "errors": [{ "message": "Clave no cumple el formato válido" }]
}
```

---

## Códigos de respuesta

- 200 Satisfactorio
- 201 Usuario creado  
- 400 Socilitud incorrecta
- 500 Error interno  

---

## Validaciones configurables

```properties
password.regexp=[A-Z][a-zA-Z0-9]+
```

---

## Base de datos (H2 en memoria)

```properties
spring.datasource.url=jdbc:h2:mem:usersdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Consola H2:  
`http://localhost:8080/h2-console`  
---

## Diagrama de arquitectura

```mermaid
graph TD
UserController --> UserRequestValidation
UserRequestValidation --> UserService
UserService --> UserRepository
UserRepository --> H2[(H2 In-Memory DB)]
```
---

## Swagger 
- En la ruta principal ubicar el archivo `swagger.yaml`
---
## Notas finales
- Todas las respuestas usan el contrato `data` + `errors`.  
- Validaciones desde regex configurables.  
- Token persistido junto al usuario.  
