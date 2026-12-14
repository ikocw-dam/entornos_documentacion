# Pendientes, errores conocidos y mejoras

**Tipos:** *Pendiente* = falta por hacer · *Error conocido* = existe y falla · *Mejora* = funciona, pero podría ir mejor.

| ID | Tipo | Módulo | Ubicación | Descripción | Prioridad |
| --- | --- | --- | --- | --- | --- |
| P-01 | Pendiente | Programación | `GestorUsuarios` / `GestorReservas` | Conectar los servicios Java con MySQL 8.0 mediante JDBC para sustituir el almacenamiento temporal en memoria (`ArrayList`) | Alta |
| P-02 | Pendiente | Programación | `Main.java` (TODO) | Completar el flujo de autenticación con control de roles (gestor frente a cliente) y cierre de sesión | Alta |
| P-03 | Pendiente | BBDD | `01-esquema.sql` / `02-datos-prueba.sql` | Añadir disparadores (*triggers*) o procedimientos almacenados para actualizar automáticamente el estado de disponibilidad de vehículos y pistas tras cada reserva o viaje | Media |
| E-01 | Error conocido | Web | `web/contacto.html` | En la primera auditoría de accesibilidad (Lighthouse / validador HTML) los campos del formulario carecían de etiquetas `<label>` vinculadas con `for` (corregido en `fd64fb3`) | Media |
| E-02 | Error conocido | Web | `web/index.html` y páginas secundarias | En la auditoría Lighthouse inicial el apartado SEO obtuvo 90/100 por ausencia de etiqueta `<meta name="description">` en algunas páginas | Baja |
| M-01 | Mejora | Programación | `Teclado.java` | Añadir validación con expresiones regulares para formatos de correo electrónico, matrícula y teléfono antes de instanciar los objetos del modelo | Media |
| M-02 | Mejora | BBDD | `01-esquema.sql` | Crear índices compuestos por fecha y estado en las tablas operativas para agilizar las consultas de historial y disponibilidad | Baja |