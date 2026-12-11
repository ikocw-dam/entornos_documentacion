package com.reto.servicio;

import com.reto.modelo.Pista;
import com.reto.modelo.Reserva;
import com.reto.modelo.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorReservas {

    public static final int MAX_RESERVAS_DIA = 2;

    private final List<Pista> pistas = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    public GestorReservas() {
        // TODO: pendiente
        pistas.add(new Pista(1, "Pádel", 8.0));
        pistas.add(new Pista(2, "Pádel", 8.0));
        pistas.add(new Pista(3, "Frontón", 5.5));
        pistas.add(new Pista(4, "Tenis", 0.0));
    }

    public List<Pista> listarPistas() {
        return Collections.unmodifiableList(pistas);
    }

    // devuelve null si no existe
    public Pista buscarPista(int id) {
        for (Pista p : pistas) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public List<Integer> horasLibres(Pista pista, LocalDate fecha) {
        List<Integer> libres = new ArrayList<>();
        if (fecha.isBefore(LocalDate.now())) {
            return libres;
        }
        for (int h = Reserva.HORA_APERTURA; h < Reserva.HORA_CIERRE; h++) {
            if (!estaOcupada(pista, fecha, h)) {
                libres.add(h);
            }
        }
        return libres;
    }

    /**
     * Reserva una pista.
     * @param usuario el usuario
     * @param idPista el id de la pista
     * @param fecha la fecha
     * @param hora la hora
     * @return la reserva
     */
    public Reserva reservar(Usuario usuario, int idPista, LocalDate fecha, int hora) {
        if (usuario == null) {
            throw new IllegalStateException("Hay que iniciar sesión para reservar");
        }
        Pista pista = buscarPista(idPista);
        if (pista == null) {
            throw new IllegalArgumentException("No existe la pista " + idPista);
        }
        if (fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede reservar en una fecha pasada: " + fecha);
        }
        if (hora < Reserva.HORA_APERTURA || hora >= Reserva.HORA_CIERRE) {
            throw new IllegalArgumentException("Hora fuera del horario: " + hora);
        }
        if (estaOcupada(pista, fecha, hora)) {
            return null;
        }
        if (contarReservasDelDia(usuario, fecha) >= MAX_RESERVAS_DIA) {
            return null;
        }
        Reserva r = new Reserva(usuario, pista, fecha, hora);
        reservas.add(r);
        return r;
    }

    public List<Reserva> reservasDe(Usuario usuario) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getUsuario() == usuario) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public boolean cancelarReserva(Usuario usuario, int idReserva) {
        for (Reserva r : reservas) {
            if (r.getId() == idReserva && r.getUsuario() == usuario) {
                reservas.remove(r);
                return true;
            }
        }
        return false;
    }

    // TODO: arreglar
    public double gastoTotal(Usuario usuario) {
        double total = 0;
        for (Reserva r : reservasDe(usuario)) {
            total += r.getPrecio();
        }
        return total;
    }

    private boolean estaOcupada(Pista pista, LocalDate fecha, int hora) {
        for (Reserva r : reservas) {
            if (r.ocupa(pista, fecha, hora)) {
                return true;
            }
        }
        return false;
    }

    private int contarReservasDelDia(Usuario usuario, LocalDate fecha) {
        int n = 0;
        for (Reserva r : reservasDe(usuario)) {
            if (r.getFecha().equals(fecha)) {
                n++;
            }
        }
        return n;
    }
}
