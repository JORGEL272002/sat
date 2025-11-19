# SAT System - Sistema Académico de Tesis

Sistema de gestión académica para tesis y proyectos de grado, migrado de Laravel PHP a Java Spring Boot.

## 🚀 Tecnologías

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Security + JWT**
- **MySQL 8.0**
- **Maven**
- **Flyway** (migraciones de base de datos)
- **Lombok**
- **MapStruct**

## 📋 Requisitos Previos

- JDK 17 o superior
- Maven 3.8+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🔧 Instalación

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd sat-java
```

### 2. Configurar Base de Datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE saf CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configurar application.properties

Editar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/saf
spring.datasource.username=root
spring.datasource.password=tu_password
```

### 4. Compilar el proyecto

```bash
mvn clean install
```

### 5. Ejecutar migraciones

Las migraciones de Flyway se ejecutarán automáticamente al iniciar la aplicación.

### 6. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

O ejecutar el JAR generado:

```bash
java -jar target/sat-system-1.0.0.jar
```

La aplicación estará disponible en: `http://localhost:8080`

## 📁 Estructura del Proyecto

```
sat-java/
├── src/main/java/com/sat/
│   ├── SatApplication.java          # Clase principal
│   ├── config/                      # Configuraciones
│   │   ├── SecurityConfig.java
│   │   ├── JpaConfig.java
│   │   └── WebConfig.java
│   ├── entity/                      # Entidades JPA
│   │   ├── Persona.java
│   │   ├── User.java
│   │   ├── Docente.java
│   │   ├── Estudiante.java
│   │   └── ...
│   ├── repository/                  # Repositorios JPA
│   ├── service/                     # Lógica de negocio
│   ├── controller/                  # Controladores REST
│   ├── dto/                         # Data Transfer Objects
│   ├── security/                    # Seguridad y JWT
│   ├── exception/                   # Manejo de excepciones
│   └── util/                        # Utilidades
├── src/main/resources/
│   ├── application.properties       # Configuración principal
│   ├── application-dev.properties   # Configuración desarrollo
│   └── db/migration/                # Scripts Flyway
└── pom.xml                          # Dependencias Maven
```

## 🔐 Autenticación

El sistema utiliza JWT (JSON Web Tokens) para autenticación.

### Login

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "123456"
}
```

Respuesta:

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "expiresIn": 86400000
}
```

### Usar el token

```http
GET /api/personas
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## 📚 API Endpoints

### Administración

- **Personas**
  - `GET /api/personas` - Listar todas
  - `GET /api/personas/{id}` - Obtener por ID
  - `POST /api/personas` - Crear nueva
  - `PUT /api/personas/{id}` - Actualizar
  - `DELETE /api/personas/{id}` - Eliminar

- **Usuarios**
  - `GET /api/usuarios` - Listar todos
  - `POST /api/usuarios` - Crear usuario
  - `PUT /api/usuarios/{id}` - Actualizar
  - `DELETE /api/usuarios/{id}` - Eliminar

- **Roles**
  - `GET /api/roles` - Listar roles
  - `POST /api/roles` - Crear rol
  - `PUT /api/roles/{id}` - Actualizar rol

### Registros

- **Docentes**: `/api/docentes`
- **Estudiantes**: `/api/estudiantes`
- **Programas Académicos**: `/api/programas-academicos`
- **Proyectos**: `/api/proyectos`
- **Metodologías**: `/api/metodologias`
- **Módulos**: `/api/modulos`
- **Pagos**: `/api/pagos`
- **Talleres**: `/api/talleres`
- **Avances**: `/api/avances-estudiante`
- **Observaciones**: `/api/observaciones`

### Reportes

- `GET /api/reportes/avance-estudiante` - Reporte de avances
- `GET /api/reportes/entregas-avance` - Reporte de entregas

## 🧪 Testing

Ejecutar tests:

```bash
mvn test
```

Ejecutar tests con cobertura:

```bash
mvn clean test jacoco:report
```

## 🔨 Comandos Maven Útiles

```bash
# Compilar sin tests
mvn clean install -DskipTests

# Ejecutar en modo desarrollo
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Generar JAR
mvn clean package

# Limpiar proyecto
mvn clean
```

## 📊 Base de Datos

### Migraciones Flyway

Las migraciones se encuentran en `src/main/resources/db/migration/`

Formato: `V{version}__{descripcion}.sql`

Ejemplo: `V1__create_persona_table.sql`

### Seeders

Los datos iniciales se cargan mediante scripts SQL en Flyway o mediante clases `@Component` con `@PostConstruct`.

## 🛡️ Seguridad

- Autenticación basada en JWT
- Autorización por roles y permisos
- Passwords encriptados con BCrypt
- Protección CSRF deshabilitada para API REST
- CORS configurado

## 📝 Credenciales por Defecto

- **Usuario**: admin
- **Contraseña**: 123456

**⚠️ IMPORTANTE**: Cambiar estas credenciales en producción.

## 🐛 Troubleshooting

### Error de conexión a MySQL

Verificar que MySQL esté ejecutándose y las credenciales sean correctas.

### Error de Flyway

Si hay problemas con migraciones:

```sql
-- Limpiar historial de Flyway
DELETE FROM flyway_schema_history;
```

### Puerto 8080 en uso

Cambiar el puerto en `application.properties`:

```properties
server.port=8081
```

## 📄 Licencia

MIT License

## 👥 Equipo de Desarrollo

Sistema migrado de Laravel PHP a Java Spring Boot.

---

**Versión**: 1.0.0  
**Última actualización**: 2025
