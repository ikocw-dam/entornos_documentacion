# RETO · Grupo Uranzu

<Qué problema resuelve el proyecto, para quién y qué partes tiene, en 3-4 frases.>
Este proyecto digitaliza y centraliza la gestión logística de Grupo Uranzu para optimizar el control de viajes, vehículos, conductores y paquetes. Está dirigido tanto al personal interno de la empresa (gestores y camioneros) como a los clientes que envían o reciben mercancías. Para ello, el sistema se divide en tres partes principales: una base de datos estructurada para organizar la información operativa, una aplicación interna para agilizar las tareas diarias y un portal web público para mejorar la comunicación y permitir el seguimiento de los envíos.

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| Cristina Estebanez | CristinaEstebanez | BBDD / Coordinación |
| Jon Alzaga | ikocw-dam | Programación / Web 


## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

<!-- Si vuestro código está en otras carpetas, corregid esta tabla. -->

| Carpeta | Contenido |
| --- | --- |
| `programacion/` | Código fuente Java |
| `bbdd/sql/` | Scripts SQL, numerados por orden de ejecución |
| `web/` | Páginas HTML y hojas de estilo |
| `docs/` | Documentación técnica |
| `evidencias/` | Historiales Git, revisiones y auditoría |

## Cómo empezar

<!-- LAB 05: completad este apartado con las dependencias reales. -->

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | <21> | Compilar y ejecutar la aplicación |
| <MySQL / MariaDB> | <8.0> | Base de datos |
| <Conector JDBC> | <...> | Conexión de Java con la base de datos |
| Navegador web | Actual | Ver la web |

### Orden de puesta en marcha

1. Crear la base de datos: ver [guía de reconstrucción](docs/bbdd/README.md).
2. <Abrir el proyecto Java en Eclipse y configurar la conexión en ...>
3. <Abrir web/index.html en el navegador.>

### Dependencias entre partes

<Qué parte necesita a cuál. Ejemplo: la aplicación Java no arranca sin la base de datos creada.>
