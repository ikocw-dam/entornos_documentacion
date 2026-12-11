# Diccionario de datos

## Tabla `Ciudades`

Guarda las ciudades registradas por país que sirven como origen o destino de los viajes.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| pais | VARCHAR(50) | No | PK | | Nombre del país al que pertenece la ciudad |
| nombre | VARCHAR(100) | No | PK | | Nombre de la ciudad |

## Tabla `Camioneros`

Guarda la información de los trabajadores conductores de la empresa.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idTrabajador | INT | No | PK | AUTO_INCREMENT | Identificador único del camionero |
| nombre | VARCHAR(50) | No | | | Nombre de pila del camionero |
| apellido | VARCHAR(80) | No | | | Apellidos del camionero |
| fechaIngreso | DATE | No | | | Fecha en la que el trabajador ingresó en la empresa |

## Tabla `Camiones`

Guarda los vehículos de transporte disponibles en la flota.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| matricula | VARCHAR(10) | No | PK | | Matrícula identificativa del camión |
| modelo | VARCHAR(50) | No | | | Marca y modelo del vehículo |
| dimensiones | VARCHAR(50) | Sí | | | Medidas o capacidad dimensional del camión |

## Tabla `Viajes`

Guarda los trayectos programados o realizados entre dos ciudades.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idViaje | INT | No | PK | AUTO_INCREMENT | Identificador único del viaje |
| fechaSalida | DATE | No | | | Fecha en la que inicia el viaje |
| horaSalida | TIME | No | | | Hora de salida del viaje |
| horaLlegada | TIME | Sí | | | Hora estimada o real de llegada al destino |
| paisOrigen | VARCHAR(50) | No | FK → Ciudades.pais | | País de salida del viaje |
| ciudadOrigen | VARCHAR(100) | No | FK → Ciudades.nombre | | Ciudad de salida del viaje |
| paisDestino | VARCHAR(50) | No | FK → Ciudades.pais | | País de destino del viaje |
| ciudadDestino | VARCHAR(100) | No | FK → Ciudades.nombre | | Ciudad de destino del viaje |

## Tabla `Paquetes`

Guarda las mercancías o envíos gestionados y asignados a un camionero.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idPaquete | INT | No | PK | AUTO_INCREMENT | Identificador único del paquete |
| peso | DECIMAL(8,2) | No | | CHECK (peso > 0) | Peso del paquete; debe ser mayor que cero |
| dimensiones | VARCHAR(50) | Sí | | | Medidas físicas del paquete |
| infoRemitente | VARCHAR(200) | Sí | | | Datos de contacto o identificación del remitente |
| nombreDest | VARCHAR(100) | No | | | Nombre completo del destinatario |
| direccionDest | VARCHAR(200) | No | | | Dirección física de entrega del paquete |
| idTrabajador | INT | No | FK → Camioneros.idTrabajador | | Camionero responsable del paquete |

## Tabla `Camioneros_Camiones`

Guarda el historial o asignación de qué camionero conduce qué camión en una fecha y hora determinadas.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idTrabajador | INT | No | PK, FK → Camioneros.idTrabajador | | Identificador del camionero asignado |
| matricula | VARCHAR(10) | No | PK, FK → Camiones.matricula | | Matrícula del camión asignado |
| fecha | DATETIME | No | PK | | Fecha y hora exacta de la asignación |

## Tabla `Camiones_Viajes`

Guarda la relación entre los camiones y los viajes en los que participan.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| matricula | VARCHAR(10) | No | PK, FK → Camiones.matricula | | Matrícula del camión que realiza el viaje |
| idViaje | INT | No | PK, FK → Viajes.idViaje | | Identificador del viaje asignado al camión |