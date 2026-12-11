# Estructura de la web

## Guía rápida

- **Ver la web:** abrir [../../web/html/index.html](../../web/html/index.html) en el navegador, o usar la extensión Live Server de VS Code.
- **Cambiar colores y tipografía:** reglas CSS en [../../web/css/estilos.css](../../web/css/estilos.css) (actualmente emplea valores directos como `#d32f2f`, `#1a1a1a` y `Arial, sans-serif`, sin variables `:root`) (ver [estilos.md](estilos.md)).
- **Añadir una página:** crearla tomando como base la estructura de cualquiera de las páginas actuales (manteniendo `<header class="header">`, `<nav class="nav">`, `<main class="container">` y `<footer class="footer">`), enlazar `../css/estilos.css` y añadir su elemento `<li><a href="...">` al menú de todas las páginas.

## Mapa de navegación

* [index.html](../../web/html/index.html) (Inicio)
* [servicios.html](../../web/html/servicios.html) (Servicios)
* [sostenibilidad.html](../../web/html/sostenibilidad.html) (Sostenibilidad)
* [pedidos-consultas.html](../../web/html/pedidos-consultas.html) (Pedidos y Consultas)
* [contacto.html](../../web/html/contacto.html) (Contacto)

## Páginas

| Archivo | Finalidad | Se llega desde |
| --- | --- | --- |
| [index.html](../../web/html/index.html) | Portada, presentación de Grupo Uranzu y resumen de servicios con tarifas base | Menú principal (`nav.nav`) de todas las páginas |
| [servicios.html](../../web/html/servicios.html) | Detalle de las modalidades de envío y tabla de tarifas base | Menú principal (`nav.nav`) de todas las páginas |
| [sostenibilidad.html](../../web/html/sostenibilidad.html) | Análisis de medidas ASG (Ambiental, Social y Gobernanza), ODS e indicadores de riesgo | Menú principal (`nav.nav`) de todas las páginas |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | Control de viajes activos, proceso de envío, formulario de nuevo pedido, cobertura y FAQ | Menú principal (`nav.nav`) de todas las páginas |
| [contacto.html](../../web/html/contacto.html) | Datos de contacto de la empresa y formulario de consultas generales | Menú principal (`nav.nav`) de todas las páginas |

## Bloques comunes

- **Cabecera:** `header.header` con logotipo textual (`div.logo` "URANZU"), título principal (`<h1>`) y subtítulo descriptivo (`<p>`), seguido de la barra de navegación fija `nav.nav`.
- **Pie:** `footer.footer` con actividad de la empresa, ubicación en Polígono Industrial ZAISA III (Irún, Guipúzcoa) y aviso de copyright 2026 de Grupo Uranzu S.L.

## Componentes importantes por página

- **[index.html](../../web/html/index.html):** tarjetas informativas (`section.card`) y rejilla flexible (`div.grid-3` con `div.caja-info`) con los 4 servicios principales y su precio base.
- **[servicios.html](../../web/html/servicios.html):** tabla responsiva (`div.tabla-contenedor > table`) con modalidades de envío y tarifas base.
- **[sostenibilidad.html](../../web/html/sostenibilidad.html):** tarjetas ASG con etiquetas (`span.badge.ambiental` / `span.badge.social`), tabla de indicadores de impacto (`table.tabla-asg`) y caja de conclusión (`div.conclusion-box`).
- **[pedidos-consultas.html](../../web/html/pedidos-consultas.html):** tabla de viajes activos con insignias de estado (`span.estado.en-camino`, `.entregado`, `.programado`), lista numerada de pasos (`ol.pasos`), formulario completo de pedidos (`form.formulario`), bloques de cobertura geográfica (`div.cobertura > article.zona`) y acordeón nativo de preguntas frecuentes (`div.faq > details > summary`).
- **[contacto.html](../../web/html/contacto.html):** tarjeta de datos de contacto y formulario con diseño oscuro (`section.card-contacto-dark > form.formulario-dark`).

## Formularios

| Página | Campo | Tipo HTML | Dato del RETO (tabla.columna o clase) |
| --- | --- | --- | --- |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `nombre` | `text, required` | `cliente.nombre` / `pedido.cliente` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `email` | `email, required` | `cliente.email` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `telefono` | `tel, required` | `cliente.telefono` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `fecha` | `date, required` | `pedido.fecha_recogida` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `origen` | `text, required` | `viaje.origen` / `pedido.origen` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `destino` | `text, required` | `viaje.destino` / `pedido.destino` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `tipo` | `select, required` | `pedido.tipo_mercancia` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `peso` | `number (min="1"), required` | `pedido.peso` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `bultos` | `number (min="1"), required` | `pedido.bultos` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `observaciones` | `textarea` | `pedido.observaciones` |
| [pedidos-consultas.html](../../web/html/pedidos-consultas.html) | `privacidad` | `checkbox, required` | Aceptación legal (sin persistencia en BD) |
| [contacto.html](../../web/html/contacto.html) | `nombre` | `text, required` | `consulta.nombre` |
| [contacto.html](../../web/html/contacto.html) | `email` | `email, required` | `consulta.email` |
| [contacto.html](../../web/html/contacto.html) | `telefono` | `tel` | `consulta.telefono` |
| [contacto.html](../../web/html/contacto.html) | `mensaje` | `textarea, required` | `consulta.mensaje` |
| [contacto.html](../../web/html/contacto.html) | `privacidad` | `checkbox, required` | Aceptación legal (sin persistencia en BD) |

## Accesibilidad y validación

| Comprobación | Estado | Observaciones |
| --- | --- | --- |
| `lang` en `<html>` | Sí | Todas las páginas incluyen `<html lang="es">`. |
| `alt` en todas las imágenes | Sí | No se emplean etiquetas `<img>` en los HTML (solo `<link rel="icon">` para el favicon). |
| `<label>` en todos los campos | No | En [pedidos-consultas.html](../../web/html/pedidos-consultas.html) todos tienen `<label for="...">`, pero en [contacto.html](../../web/html/contacto.html) los inputs solo usan `placeholder` sin `<label>` asociado. |
| Un solo `<h1>` por página | Sí | Cada página contiene un único `<h1>` en `header.header`. |
| Validador W3C sin errores | Sí | Validado correctamente ("No errors or warnings to show") → [pendientes.md](pendientes.md). |
| Lighthouse, accesibilidad | Pendiente | Ejecutar auditoría en navegador y anotar puntuación (0-100) por página. |