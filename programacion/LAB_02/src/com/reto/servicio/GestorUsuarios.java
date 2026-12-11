package com.reto.servicio;

import com.reto.modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio encargado de gestionar el registro, búsqueda y autenticación
 * de los usuarios del sistema, así como el estado de la sesión activa.
 *
 * @author Equipo Reto 1DAM
 * @version 1.0
 */
public class GestorUsuarios {

    /** Número máximo de usuarios que pueden registrarse simultáneamente en el sistema. */
    public static final int MAX_USUARIOS = 50;

    /** Lista interna de usuarios registrados en la aplicación. */
    private final List<Usuario> usuarios = new ArrayList<>();

    /** Referencia al usuario que mantiene la sesión iniciada actualmente, o {@code null} si no hay sesión. */
    private Usuario usuarioActivo;

    /**
     * Construye un nuevo gestor de usuarios con el listado inicialmente vacío y sin sesión activa.
     */
    public GestorUsuarios() {
        // No hace falta inicializar nada más: la lista empieza vacía.
    }

    /**
     * Registra un nuevo usuario en el sistema si el nombre no está ocupado
     * y no se ha alcanzado el límite máximo de capacidad.
     *
     * @param nombre     Nombre identificativo del nuevo usuario.
     * @param contrasena Contraseña de acceso del nuevo usuario.
     * @return {@code true} si el usuario se ha registrado correctamente; {@code false} si
     *         el nombre ya existe o se ha alcanzado {@value #MAX_USUARIOS} usuarios.
     * @throws IllegalArgumentException Si el nombre o la contraseña no cumplen las reglas de validación de {@link Usuario}.
     */
    public boolean registrarUsuario(String nombre, String contrasena) {
        if (buscarUsuario(nombre) != null) {
            return false;
        }
        if (usuarios.size() >= MAX_USUARIOS) {
            return false;
        }
        usuarios.add(new Usuario(nombre, contrasena));
        return true;
    }

    /**
     * Busca un usuario registrado cuyo nombre coincida con el indicado
     * (sin distinguir entre mayúsculas y minúsculas).
     *
     * @param nombre Nombre del usuario a buscar.
     * @return El objeto {@link Usuario} correspondiente si existe, o {@code null} si no se encuentra.
     */
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.tieneNombre(nombre)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Inicia sesión en el sistema validando el nombre y la contraseña proporcionados.
     * Si las credenciales son correctas, establece al usuario como usuario activo.
     *
     * @param nombre     Nombre del usuario que intenta iniciar sesión.
     * @param contrasena Contraseña introducida.
     * @return {@code true} si las credenciales son válidas y se inicia sesión;
     *         {@code false} si el usuario no existe o la contraseña no coincide.
     */
    public boolean iniciarSesion(String nombre, String contrasena) {
        Usuario u = buscarUsuario(nombre);
        if (u == null || !u.comprobarContrasena(contrasena)) {
            return false;
        }
        usuarioActivo = u;
        return true;
    }

    /**
     * Cierra la sesión actual estableciendo el usuario activo a {@code null}.
     */
    public void cerrarSesion() {
        usuarioActivo = null;
    }

    /**
     * Indica si existe actualmente algún usuario con la sesión iniciada.
     *
     * @return {@code true} si hay un usuario activo; {@code false} en caso contrario.
     */
    public boolean haySesionIniciada() {
        return usuarioActivo != null;
    }

    /**
     * Devuelve el usuario que tiene la sesión iniciada en este momento.
     *
     * @return El {@link Usuario} activo, o {@code null} si no hay ninguna sesión iniciada.
     */
    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    /**
     * Devuelve el número total de usuarios registrados actualmente en el sistema.
     *
     * @return Cantidad de usuarios almacenados.
     */
    public int contarUsuarios() {
        return usuarios.size();
    }
}