# Pendientes y mejoras

## Validación W3C

- **Estado:** sin errores ni advertencias en el validador del W3C (*No errors or warnings to show*).

## Mejoras de accesibilidad y estructura

- **[contacto.html](html/contacto.html):** añadir etiquetas `<label>` asociadas (`for="..."`) a los campos del formulario (`nombre`, `email`, `telefono` y `mensaje`), ya que actualmente solo usan `placeholder`.
- **[pedidos-consultas.html](html/pedidos-consultas.html):** incluir `<link rel="icon" href="../Img/favicon.png">` en el `<head>` para mantener la coherencia con el resto de páginas.
- **Política de privacidad:** crear y enlazar la página legal correspondiente en el enlace *"Leer Más"* de [contacto.html](html/contacto.html) (actualmente apunta a `#`).
- **Auditoría Lighthouse:** ejecutar la comprobación de accesibilidad en cada página y anotar la puntuación en la documentación.

## Mejoras de CSS

- **[css/estilos.css](css/estilos.css):** definir variables CSS en `:root` (`--color-principal`, `--color-oscuro`, `--color-fondo`) para centralizar los colores en lugar de repetir valores hexadecimales sueltos.
- **Limpieza de código:** eliminar clases sin uso en `css/estilos.css` (`.pendiente`, `.imagen-sencilla`) y sustituir el estilo en línea `style="margin-top: 30px;"` en [sostenibilidad.html](html/sostenibilidad.html) por una clase CSS.