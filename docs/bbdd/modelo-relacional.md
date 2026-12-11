# Modelo relacional

<!-- LAB 03: una línea por tabla. Marcad la clave primaria con PK y cada clave
     foránea con FK → TABLA.columna. El ejemplo es genérico: sustituidlo. -->

```text
CIUDADES (pais PK, nombre PK)
CAMIONEROS (idTrabajador PK, nombre, apellido, fechaIngreso)
CAMIONES (matricula PK, modelo, dimensiones)
VIAJES (idViaje PK, fechaSalida, horaSalida, horaLlegada, paisOrigen FK → CIUDADES.pais, ciudadOrigen FK → CIUDADES.nombre, paisDestino FK → CIUDADES.pais, ciudadDestino FK → CIUDADES.nombre)
PAQUETES (idPaquete PK, peso, dimensiones, infoRemitente, nombreDest, direccionDest, idTrabajador FK → CAMIONEROS.idTrabajador)
CAMIONEROS_CAMIONES (idTrabajador PK FK → CAMIONEROS.idTrabajador, matricula PK FK → CAMIONES.matricula, fecha PK)
CAMIONES_VIAJES (matricula PK FK → CAMIONES.matricula, idViaje PK FK → VIAJES.idViaje)
```

## Relaciones

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
| --- | --- | --- | --- |
| CAMIONEROS – PAQUETES | 1:N | Un camionero lleva 1 o muchos paquetes; cada paquete es llevado por un solo camionero | `ON DELETE RESTRICT`: no se puede borrar un camionero si tiene paquetes asignados |
| CIUDADES – VIAJES | 1:N | En una ciudad (origen o destino) se realizan 0 o muchos viajes; cada viaje tiene una ciudad de origen y una de destino | `ON DELETE RESTRICT`: no se puede borrar una ciudad asociada a algún viaje |
| CAMIONEROS – CAMIONES (vía `CAMIONEROS_CAMIONES`) | N:M | Un camionero conduce muchos camiones en distintas fechas y horas; un camión es conducido por muchos camioneros | `ON DELETE RESTRICT`: no se puede borrar un camionero o camión si tiene registros en el historial |
| CAMIONES – VIAJES (vía `CAMIONES_VIAJES`) | N:M | Un camión realiza muchos viajes; un viaje es realizado por uno o varios camiones | `ON DELETE RESTRICT`: no se puede borrar un camión o un viaje si están vinculados |

## Transformación desde el modelo E-R

Para pasar del diagrama Entidad-Relación al esquema relacional se realizaron las siguientes transformaciones:

* **Relaciones 1:N:** La relación *Llevan* entre `CAMIONEROS` y `PAQUETES` se resolvió propagando la clave primaria del lado 1 (`idTrabajador`) a la tabla `PAQUETES` como clave foránea. De igual manera, en la relación *Se realizan* entre `CIUDADES` y `VIAJES`, la clave primaria compuesta de `CIUDADES` (`pais`, `nombre`) se propagó a `VIAJES` como clave foránea (desdoblada en origen y destino en el esquema físico).
* **Relaciones N:M (Tablas intermedias):** La relación muchos a muchos entre `CAMIONEROS` y `CAMIONES` se convirtió en la tabla `CAMIONEROS_CAMIONES`, cuya clave primaria une ambas claves foráneas (`idTrabajador`, `matricula`) junto con el atributo propio `fecha` para registrar el historial. Del mismo modo, la relación *Hacen* entre `CAMIONES` y `VIAJES` se transformó en la tabla intermedia `CAMIONES_VIAJES` con clave primaria compuesta por `matricula` e `idViaje`.
* **Desglose de atributos compuestos:** La información del destinatario en la entidad `PAQUETES` se dividió en dos columnas atómicas (`nombreDest` y `direccionDest`) para estructurar mejor los datos y facilitar las consultas.
## Diagrama (opcional, Mermaid)

<!-- GitHub y GitLab dibujan este bloque. Sustituid el ejemplo o borradlo. -->

```mermaid
erDiagram
    USUARIO ||--o{ RESERVA : realiza
    USUARIO {
        int id_usuario PK
        varchar nombre
        varchar email UK
        date fecha_alta
    }
    RESERVA {
        int id_reserva PK
        date fecha
        int id_usuario FK
    }
```
