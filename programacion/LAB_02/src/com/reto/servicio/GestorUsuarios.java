package com.reto.servicio;

import com.reto.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class GestorUsuarios {

    public static final int MAX_USUARIOS = 50;

    // TODO: cambiar
    private final List<Usuario> usuarios = new ArrayList<>();
    private Usuario usuarioActivo;

    public GestorUsuarios() {
        // No hace falta inicializar nada más: la lista empieza vacía.
    }

    public boolean registrarUsuario(String nombre, String contrasena) {
        if (buscarUsuario(nombre) != null) {
            return false;
        }
        // TODO: revisar
        if (usuarios.size() >= MAX_USUARIOS) {
            return false;
        }
        usuarios.add(new Usuario(nombre, contrasena));
        return true;
    }

    /**
     * Método buscarUsuario.
     * @param nombre el nombre
     * @return Usuario
     */
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.tieneNombre(nombre)) {
                return u;
            }
        }
        return null;
    }

    public boolean iniciarSesion(String nombre, String contrasena) {
        Usuario u = buscarUsuario(nombre);
        if (u == null || !u.comprobarContrasena(contrasena)) {
            return false;
        }
        usuarioActivo = u;
        return true;
    }

    // pone el usuario activo a null
    public void cerrarSesion() {
        usuarioActivo = null;
    }

    public boolean haySesionIniciada() {
        return usuarioActivo != null;
    }

    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    public int contarUsuarios() {
        return usuarios.size();
    }
}
