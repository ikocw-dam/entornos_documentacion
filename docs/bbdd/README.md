# Documentación de la base de datos

- [Diagrama E-R](modelo-er.png)
- [Modelo relacional](modelo-relacional.md)
- [Diccionario de datos](diccionario-datos.md)
- [Script de esquema (DDL)](../../bbdd/sql/01-esquema.sql)
- [Script de datos de prueba (DML)](../../bbdd/sql/02-datos-prueba.sql)

## Cómo reconstruir la base de datos

Requisitos: MySQL 8 o MariaDB 10, usuario con permiso para crear bases de datos.

Desde la raíz del repositorio:

1. Crear la base de datos y las tablas:

   ```bash
   mysql -u root -p < bbdd/sql/Uranzu.sql
   ```

2. Cargar los datos de prueba:

   ```bash
   mysql -u root -p Uranzu < bbdd/sql/02-datos-prueba.sql
   ```

3. Comprobar:

   ```bash
   mysql -u root -p Uranzu -e "SHOW TABLES;"
   ```

   Deben aparecer las tablas: `Ciudades`, `Camioneros`, `Camiones`, `Viajes`, `Paquetes`, `Camioneros_Camiones`, `Camiones_Viajes`

## Probado por

| Persona | Entorno | Fecha | Resultado |
| --- | --- | --- | --- |
| Cristina Estebanez | MySQL 8.0 (reconstrucción limpia desde `01-esquema.sql` y `02-datos-prueba.sql`) | DD/MM/2026 | Correcto (tablas y datos cargados sin errores) |