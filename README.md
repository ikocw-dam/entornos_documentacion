# RETO · Grupo Uranzu

Este proyecto digitaliza y centraliza la gestión logística de Grupo Uranzu para optimizar el control de viajes, vehículos, conductores y paquetes. Está dirigido tanto al personal interno de la empresa (gestores y camioneros) como a los clientes que envían o reciben mercancías. Para ello, el sistema se divide en tres partes principales: una base de datos estructurada para organizar la información operativa, una aplicación interna para agilizar las tareas diarias y un portal web público para mejorar la comunicación y permitir el seguimiento de los envíos.

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| --- | --- | --- |
| Cristina Estebanez | CristinaEstebanez | BBDD / Coordinación |
| Jon Alzaga | ikocw-dam | Programación / Web |

## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

| Carpeta | Contenido |
| --- | --- |
| `programacion/LAB_02/` | Código fuente Java organizado en los paquetes `com.reto.app`, `com.reto.modelo` y `com.reto.servicio` |
| `bbdd/sql/` | Scripts SQL de creación de esquema (`01-esquema.sql` / `Uranzu.sql`) y datos de prueba (`02-datos-prueba.sql`) |
| `web/` | Páginas HTML y hojas de estilo CSS del portal web |
| `docs/` | Documentación técnica, Javadoc, trazabilidad y registro de decisiones |
| `evidencias/` | Historiales Git, revisiones y capturas de auditoría (Lighthouse) |

## Cómo empezar

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 o superior (probado en JDK 27) | Compilar, ejecutar la aplicación Java y generar el Javadoc |
| MySQL | 8.0 | Crear y consultar la base de datos relacional |
| Conector JDBC | No requerido en v1.0 | La aplicación Java actual trabaja con almacenamiento en memoria (sin conexión activa a BD) |
| Navegador web | Actual (Chrome, Edge, Firefox) | Visualizar el portal web y ejecutar auditorías Lighthouse |

### Orden de puesta en marcha

1. **Base de datos:** Ejecutar los scripts de `bbdd/sql/` en MySQL siguiendo la [guía de reconstrucción](docs/bbdd/README.md).
2. **Aplicación Java:** Abrir el proyecto `programacion/LAB_02` en Eclipse (o compilar `src/com/reto/...`) y ejecutar la clase principal `com.reto.app.Main`.
3. **Portal web:** Abrir `web/index.html` directamente en el navegador web (o mediante *Live Server* en VS Code).

### Dependencias entre partes

- **Ejecución independiente:** En la versión actual, cada módulo puede probarse de forma autónoma: la aplicación de consola Java gestiona los datos en memoria mediante colecciones estándar sin requerir el servidor MySQL levantado, y el portal web es estático (HTML5 y CSS3).
- **Relación funcional:** Los tres módulos comparten las reglas de negocio y la estructura de entidades del proyecto, quedando preparada la futura integración entre la capa de servicios Java y el esquema relacional de MySQL.git add README.md