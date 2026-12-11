# Decisiones técnicas

<!-- LAB 05: tres decisiones, mejor de módulos distintos. Cada una con al menos
     una alternativa real descartada. El ejemplo DT-01 es orientativo: sustituidlo. -->

## DT-01. Tabla intermedia para usuarios y actividades

- **Módulo:** Bases de Datos
- **Fecha:** <2026-11-xx>
- **Contexto:** un usuario puede apuntarse a varias actividades y cada actividad tiene varios usuarios.
- **Alternativas consideradas:**
  1. Guardar la lista de actividades en una columna de texto de `usuario`. Descartada: no permite claves foráneas ni consultar por actividad.
  2. Tabla intermedia `inscripcion(id_usuario, id_actividad, fecha)`.
- **Decisión:** opción 2.
- **Consecuencias:** la clase `InscripcionDAO` gestiona la tabla; la web necesita una página de inscripciones.

## DT-02. <Añadir diseño responsivo>

- **Módulo:** <Lenguaje de marcas>
- **Fecha:** <11/12/2026>
- **Contexto:** <El diseño no estaba adaptado para dispositivos móviles ya que empezamos diseñando la web para PC.>
- **Alternativas consideradas:**
  1. <Reajustar todo a mano con CSS.>
  2. <Añadir un diseño responsivo.>
- **Decisión:** <Añadir el diseño responsivo para que la página web pueda ser visualizada sin problemas en diferentes tamaños de pantalla>
- **Consecuencias:** <Mejora de accesibilidad>

## DT-03. <Título de la decisión>

- **Módulo:** <...>
- **Fecha:** <...>
- **Contexto:** <...>
- **Alternativas consideradas:**
  1. <...>
  2. <...>
- **Decisión:** <...>
- **Consecuencias:** <...>
