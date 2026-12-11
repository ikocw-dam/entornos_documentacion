# Documentación de Programación

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| `Teclado` | `com.reto.app` | Lectura y validación de enteros, texto y fechas introducidos por consola |

## Cómo generar el Javadoc

1. En Eclipse: *Project → Generate Javadoc…*
2. Javadoc command: `<ruta-del-JDK>/bin/javadoc`
3. Visibilidad: *Protected*.
4. Destination: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/src -subpackages com.reto.app -encoding UTF-8 -charset UTF-8 -docencoding UTF-8