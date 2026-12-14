# Trazabilidad de una funcionalidad

**Funcionalidad:** Registro y alta de un nuevo usuario en el sistema

| Capa | Elemento | Detalle |
| --- | --- | --- |
| Web | `web/contacto.html` (formulario de alta / contacto) | Formulario HTML5 con campos etiquetados (`<label for="...">`) para nombre, correo electrónico y datos de solicitud |
| Java | `com.reto.servicio.GestorUsuarios` (`registrarUsuario` / `altaUsuario`) y `com.reto.modelo.Usuario` | Valida que los campos obligatorios no estén vacíos, comprueba que el correo electrónico no esté duplicado y crea la instancia `Usuario` |
| BBDD | Tabla `usuario` (en `bbdd/sql/01-esquema.sql`) | Almacena el identificador (`id_usuario`, `PRIMARY KEY`), nombre, correo electrónico (`UNIQUE`) y perfil/rol del usuario |

## Recorrido

Cuando una persona introduce sus datos en el formulario web y pulsa enviar, la capa de presentación recoge los valores de entrada validando los tipos básicos en HTML5 (`required`, `type="email"`). A continuación, la capa lógica en Java (`GestorUsuarios`) verifica las reglas de negocio —comprobando que el formato sea válido y que no exista ya otro `Usuario` registrado con el mismo correo— antes de registrar la entidad. Finalmente, en el modelo relacional (`01-esquema.sql`), el registro queda persistido en la tabla correspondiente; si el correo electrónico ya existe o falta un campo obligatorio, la validación de negocio y la restricción `UNIQUE` de MySQL impiden la inserción duplicada y devuelven un aviso de error al usuario.