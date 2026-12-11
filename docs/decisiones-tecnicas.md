# Decisiones técnicas

## DT-01. Tabla intermedia para usuarios y actividades

- **Módulo:** Bases de Datos
- **Fecha:** 11/12/2026
- **Contexto:** un usuario puede apuntarse a varias actividades y cada actividad tiene varios usuarios.
- **Alternativas consideradas:**
  1. Guardar la lista de actividades en una columna de texto de `usuario`. Descartada: no permite claves foráneas ni consultar por actividad.
  2. Tabla intermedia `inscripcion(id_usuario, id_actividad, fecha)`.
- **Decisión:** opción 2.
- **Consecuencias:** la clase `InscripcionDAO` gestiona la tabla; la web necesita una página de inscripciones.

## DT-02. Añadir diseño responsivo

- **Módulo:** Lenguaje de marcas
- **Fecha:** 11/12/2026
- **Contexto:** El diseño no estaba adaptado para dispositivos móviles ya que empezamos diseñando la web para PC.
- **Alternativas consideradas:**
  1. Reajustar todo a mano con CSS.
  2. Añadir un diseño responsivo.
- **Decisión:** Opción 2: añadir el diseño responsivo para que la página web pueda ser visualizada sin problemas en diferentes tamaños de pantalla.
- **Consecuencias:** Mejora de accesibilidad.

## DT-03. Uso del validador

- **Módulo:** Lenguaje de Marcas.
- **Fecha:** 11/12/2026
- **Contexto:** La tarea requería revisar la página web usando un validador para ver si esta necesitaba cambios o había algún error.
- **Alternativas consideradas:**
  1. Utilizar un recurso de revisión.
  2. Preguntarle a la IA.
- **Decisión:** Opción 1: hemos usado la página Nu HTML Checker para validar cada uno de los apartados del nav individualmente. No nos ha salido ningún mensaje de error o feedback para cambiar algo. Hemos adjuntado las capturas con los resultados de cada validación.
- **Consecuencias:** Nos aseguramos de que la página web es funcional.
