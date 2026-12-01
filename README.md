# Sistema de Facturación – Spring Boot MVC

Aplicación web para que pequeños proveedores registren a sus clientes y productos y emitan facturas que se pueden descargar en **PDF** y **XML**. Se desarrolló como Proyecto 1 del curso Programación IV de la Universidad Nacional de Costa Rica (2024).

<!-- Captura: agregar docs/captura-facturas.png y mostrarla aquí -->

## Funcionalidades

- Registro e inicio de sesión de usuarios con **Spring Security** (contraseñas cifradas) y validación de datos (por ejemplo, cédulas de 9 dígitos).
- CRUD de **proveedores**, **clientes** y **productos**. Cada proveedor administra solo sus propios datos.
- **Pantalla de inicio** después de iniciar sesión, con acceso a cada módulo.
- Creación de **facturas** con cliente, productos y fecha de emisión, y **listado de las facturas** de cada proveedor.
- Exportación de cada factura a **PDF** (iText) y **XML** (Jakarta XML Binding).
- Vistas renderizadas en el servidor con **Thymeleaf** y un layout común.

## Tecnologías

| Capa | Tecnología |
|------|------------|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.2 (Web, Data JPA, Security, Validation) |
| Vistas | Thymeleaf + Layout Dialect + Thymeleaf Extras Spring Security |
| Base de datos | MySQL 8 con Hibernate/JPA |
| Documentos | iText 5 (PDF), Jakarta XML Bind (XML) |
| Utilidades | Lombok, Maven Wrapper |

## Arquitectura

El código está organizado en tres capas:

```
src/main/java/org/grupo_e/proyecto1_grupoe/
├── logic/          # Entidades JPA (Cliente, Factura, Producto, Provedor, Usuario, Rol) y seguridad
├── data/           # Repositorios, DTOs, mappers y servicios (interfaces + implementación)
└── presentation/   # Controladores MVC
src/main/resources/templates/presentation/   # Vistas Thymeleaf
```

## Cómo ejecutarlo

**Requisitos:** JDK 17 y MySQL 8.

1. Crea la base de datos:
   ```sql
   CREATE DATABASE proyecto1_grupoe;
   ```
2. Define las credenciales de MySQL como variables de entorno:
   ```bash
   export DB_USER=root
   export DB_PASSWORD=tu_contraseña
   ```
3. Ejecuta la aplicación (Hibernate crea las tablas automáticamente):
   ```bash
   ./mvnw spring-boot:run
   ```
4. Abre <http://localhost:8080>, crea un usuario en **/register** e inicia sesión.

## Mi aporte

Proyecto en equipo de 4 personas. Hice 17 de los 42 commits del repositorio original:

- Las interfaces de servicio, los repositorios y los mappers de la capa de datos, con sus implementaciones.
- Los controladores y las vistas Thymeleaf para registrar, ver y editar clientes, productos y proveedores, más los estilos de las tablas.
- La validación de datos en todas las entidades.
- La parte de facturación: el DTO y el servicio de facturas, y los ajustes a la exportación en PDF y XML.

## Equipo

- Minor Brenes Aguilar – [@MinorBA](https://github.com/MinorBA)
- Keilyn Córdoba – [@Gorgona05](https://github.com/Gorgona05)
- Felipe Masís – [@mabo98](https://github.com/mabo98)
- Kenny Wanchope – [@Kenchope](https://github.com/Kenchope)

## Próximas mejoras

- Agregar pruebas unitarias a los servicios y pruebas de integración a los controladores.
- Ajustar el formato XML al estándar de factura electrónica de Hacienda de Costa Rica (v4.4).
- Agregar Docker Compose para levantar la aplicación y MySQL con un solo comando.
