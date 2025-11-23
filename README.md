# AgroMarket

Proyecto de ejemplo: backend monorepo MVC para un marketplace agrícola.

Estructura principal:

- `Model/` — documentación del modelo (DER, UML, diccionario de datos, reglas)
- `View/` — mockups y flujos de pantallas (mockups ASCII)
- `Controller/` — casos de uso, secuencias, reglas de validación
- `src/main/java/com/agromarket/...` — código Java (entities, controllers, services, repositories, dto, security)
- `src/main/resources/application.properties` — configuración de BD

Conexión MySQL (por defecto en `application.properties`):

Host: `127.0.0.1`
Port: `3306`
Database: `agromarket_db`
Username: `root`
Password: `1234`

Cómo usar:

1. Copiar/pegar el proyecto en tu workspace.
2. Ejecutar `mvn spring-boot:run` desde la carpeta `AgroMarket`.
3. Endpoints REST disponibles en `/api/...` (ver controladores en `src/main/java/com/agromarket/controllers`).
