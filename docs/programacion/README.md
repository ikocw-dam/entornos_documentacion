# Documentación de Programación

- [Javadoc generado (HTML)](javadoc/index.html)
- [Código fuente (`programacion/LAB_02/src`)](../../programacion/LAB_02/src)

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| `Main` | `com.reto.app` | Punto de entrada de la aplicación y gestión del menú interactivo por consola |
| `Teclado` | `com.reto.app` | Lectura y validación de enteros, texto y fechas introducidos por consola |
| `Pista` | `com.reto.modelo` | Modelo de pista deportiva con identificador, deporte y tarifa por hora |
| `Reserva` | `com.reto.modelo` | Modelo de reserva con validación de horario, cálculo de precio y comprobación de ocupación |
| `Usuario` | `com.reto.modelo` | Modelo de usuario registrado con validación y comprobación de credenciales |
| `GestorReservas` | `com.reto.servicio` | Gestión del catálogo de pistas, disponibilidad horaria, creación/cancelación de reservas y gasto total |
| `GestorUsuarios` | `com.reto.servicio` | Registro, búsqueda y autenticación de usuarios y control de la sesión activa |

## Cómo generar el Javadoc

1. En Eclipse: *Project → Generate Javadoc…*
2. Javadoc command: `<ruta-del-JDK>/bin/javadoc`
3. Visibilidad: *Protected* (o *Private* si se desean incluir los métodos auxiliares internos).
4. Destination: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/LAB_02/src -subpackages com.reto -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```