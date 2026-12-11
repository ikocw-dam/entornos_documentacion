package com.reto.modelo;

/**
 * Representa un usuario registrado en el sistema de gestión del polideportivo.
 * Almacena el nombre identificativo (normalizado sin espacios laterales) y la contraseña
 * de acceso, proporcionando métodos para su autenticación y comparación.
 *
 * @author Equipo Reto 1DAM
 * @version 1.0
 */
public class Usuario {

    /** Longitud mínima exigida para la contraseña de un usuario. */
    public static final int LONGITUD_MINIMA_CONTRASENA = 4;

    /** Nombre único del usuario registrado. */
    private final String nombre;

    /** Contraseña de acceso del usuario. */
    private final String contrasena;

    /**
     * Construye un nuevo objeto {@code Usuario} validando que el nombre no esté vacío
     * y que la contraseña cumpla la longitud mínima requerida.
     *
     * @param nombre     Nombre del usuario; no puede ser {@code null} ni estar en blanco.
     * @param contrasena Contraseña del usuario; debe tener al menos {@value #LONGITUD_MINIMA_CONTRASENA} caracteres.
     * @throws IllegalArgumentException Si el {@code nombre} es nulo o está en blanco,
     *                                  o si la {@code contrasena} es nula o demasiado corta.
     */
    public Usuario(String nombre, String contrasena) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (contrasena == null || contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener al menos " + LONGITUD_MINIMA_CONTRASENA + " caracteres");
        }
        this.nombre = nombre.trim();
        this.contrasena = contrasena;
    }

    /**
     * Devuelve el nombre del usuario.
     *
     * @return El nombre del usuario sin espacios en los extremos.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Verifica si la contraseña proporcionada coincide exactamente con la del usuario.
     *
     * @param intento Contraseña a comprobar.
     * @return {@code true} si {@code intento} coincide con la contraseña almacenada;
     *         {@code false} en caso contrario.
     */
    public boolean comprobarContrasena(String intento) {
        return contrasena.equals(intento);
    }

    /**
     * Comprueba si el nombre del usuario coincide con otro nombre dado,
     * ignorando diferencias entre mayúsculas y minúsculas y espacios laterales.
     *
     * @param otroNombre Nombre con el que se desea comparar.
     * @return {@code true} si ambos nombres son equivalentes; {@code false} si {@code otroNombre}
     *         es {@code null} o no coincide.
     */
    public boolean tieneNombre(String otroNombre) {
        return otroNombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    /**
     * Devuelve la representación textual del usuario, correspondiente a su nombre.
     *
     * @return El nombre del usuario.
     */
    @Override
    public String toString() {
        return nombre;
    }
}