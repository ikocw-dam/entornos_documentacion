package com.reto.modelo;

public class Usuario {

    public static final int LONGITUD_MINIMA_CONTRASENA = 4;

    private final String nombre;
    private final String contrasena;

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

    public String getNombre() {
        return nombre;
    }

    public boolean comprobarContrasena(String intento) {
        return contrasena.equals(intento);
    }

    /**
     * Compara el nombre.
     */
    public boolean tieneNombre(String otroNombre) {
        return otroNombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    @Override
    public String toString() {
        return nombre;
    }
}
