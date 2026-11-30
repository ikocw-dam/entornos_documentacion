# Documentación de la base de datos

- [Diagrama E-R](modelo-er.png)
- [Modelo relacional](modelo-relacional.md)
- [Diccionario de datos](diccionario-datos.md)
- [Scripts SQL](../../bbdd/sql/Uranzu.sql)

## Cómo reconstruir la base de datos

Requisitos: MySQL 8 o MariaDB 10, usuario con permiso para crear bases de datos.

Desde la raíz del repositorio:

1. Crear la base de datos vacía:

   ```bash
   mysql -u root -p -e "CREATE DATABASE Uranzu;"
   ```

2. Crear las tablas:

   ```bash
   mysql -u root -p Uranzu < bbdd/sql/01-esquema.sql
   ```

3. Cargar los datos de prueba:

   ```bash
  mysql -u root -p Uranzu < bbdd/sql/02-datos-prueba.sql
   ```

4. Comprobar:

   ```bash
   mysql -u root -p Uranzu -e "SHOW TABLES;"
   ```

  Deben aparecer las tablas: `Ciudades`, `Camioneros`, `Camiones`, `Viajes`, `Paquetes`, `Camioneros_Camiones`, `Camiones_Viajes`

## Probado por

| Fecha | Quién | Resultado |
| --- | --- | --- |
| <2026-11-30> | Jon | Reconstruida sin errores |
