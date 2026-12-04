# Estilos de la web

## Archivos CSS y orden de carga

1. [css/estilos.css](css/estilos.css): único archivo CSS del proyecto; contiene el reseteo base, la maquetación principal con CSS Grid, los componentes comunes, los estilos específicos de las páginas de contacto y pedidos, y las *media queries* adaptables.

## Variables

Actualmente `css/estilos.css` **no define variables CSS (`:root`)**, sino que utiliza valores hexadecimales directos de forma repetida en sus reglas:

| Valor actual (sin variable) | Uso en la web |
| --- | --- |
| `#d32f2f` / `#9a0007` | Color corporativo rojo (cabecera en degradado, botones `.boton`, bordes superiores de tarjetas, encabezados de tabla, enlaces activos y acentos) |
| `#1a1a1a` / `#1e1e1e` | Color oscuro (barra de navegación `.nav`, pie `.footer`, bordes de `.caja-info` y formulario oscuro `.card-contacto-dark`) |
| `#f0f2f5` | Color de fondo general del `body` |
| `#ffffff` | Fondo de tarjetas `.card`, tablas y texto sobre fondos oscuros o rojos |
| `#2c3e50` / `#4a5568` | Color del texto principal y textos descriptivos secundarios |
| `Arial, sans-serif` | Tipografía base definida en `body` e heredada en formularios[cite: 6] |

## Clases reutilizables

| Clase | Dónde se usa | Qué hace |
| --- | --- | --- |
| `.header` y `.logo` | Todas las páginas | Cabecera con degradado rojo y logotipo textual blanco redondeado |
| `.nav` y `.active` | Todas las páginas | Barra de navegación fija superior (`sticky`), en columna en móvil y horizontal en escritorio; `.active` resalta la página actual |
| `.container` | Todas las páginas | Contenedor principal centrado con ancho máximo de `1100px` |
| `.footer` | Todas las páginas | Pie de página oscuro con texto centrado |
| `.card` | Todas las páginas | Tarjeta blanca con borde redondeado, sombra suave y borde superior rojo de `5px` |
| `.grid-3` y `.caja-info` | `index.html`, `sostenibilidad.html` | Rejilla flexible (`flex-wrap`) de bloques informativos con barra lateral oscura |
| `.tabla-contenedor` / `.table-responsive` | `servicios.html`, `sostenibilidad.html`, `pedidos-consultas.html` | Contenedor con desplazamiento horizontal (`overflow-x: auto`) para tablas |
| `.badge` (`.ambiental`, `.social`) | `sostenibilidad.html` | Etiquetas redondeadas de colores para clasificar indicadores ASG |
| `.estado` (`.en-camino`, `.entregado`, `.programado`) | `pedidos-consultas.html` | Insignias de color para el estado de los envíos en la tabla |
| `.formulario`, `.campo`, `.boton` | `pedidos-consultas.html` | Estructura flexible de formularios con campos a 1 o 2 columnas y botón rojo |
| `.card-contacto-dark`, `.formulario-dark` | `contacto.html` | Variante oscura de tarjeta y formulario con campos de línea inferior[cite: 1, 2, 3, 4, 5, 6] |

## Diseño adaptable

La hoja de estilos sigue un enfoque **Mobile First** (los estilos base corresponden a pantallas móviles y se amplían al crecer el ancho):

| Media query | Qué cambia |
| --- | --- |
| Base (menor de `768px`) | El menú `.nav ul` se apila en columna (`flex-direction: column`) y todos los campos `.campo` del formulario ocupan el `100%` del ancho |
| `min-width: 768px` | El menú `.nav ul` pasa a fila horizontal centrada (`flex-direction: row`), los campos `.campo` se reparten en 2 columnas (`calc(50% - 16px)`) salvo `.campo.completo`, y aumenta el espacio en `.cobertura` |
| `min-width: 1024px` | Aumenta el `gap` general del `body` de `20px` a `30px`, el relleno interno de `.card` pasa de `24px` a `40px` y el `<h1>` de cabecera crece a `28px`[cite: 6] |

## Cómo modificar los estilos sin romper la web

1. **No alterar las áreas del Grid:** en `body` están definidas las áreas `"cabecera"`, `"navegacion"`, `"contenido"` y `"pie"` asignadas a `.header`, `.nav`, `.container` y `.footer`. No cambiar sus nombres de `grid-area` ni eliminar `min-width: 0` en `.container` (evita que las tablas desborden en móvil).
2. **Cambiar el color corporativo de forma uniforme:** al no existir `:root`, buscar todas las apariciones de `#d32f2f` (y su variante oscura `#9a0007` / `#b71c1c` en degradados y `:hover`) en `css/estilos.css` para sustituirlas conjuntamente, o declarar variables al inicio del archivo y reemplazar los códigos sueltos.
3. **Respetar el orden Mobile First:** añadir los estilos base primero y colocar las adaptaciones para tablet/escritorio dentro de los bloques `@media (min-width: 768px)` y `@media (min-width: 1024px)` al final de cada sección para no sobrescribir las reglas responsivas.
4. **Reutilizar los contenedores existentes:** al crear secciones nuevas en cualquier HTML, envolver el contenido dentro de `<main class="container">` y usar `<section class="card">` para mantener márgenes, sombras y bordes coherentes en toda la web[cite: 1, 2, 3, 4, 5, 6].