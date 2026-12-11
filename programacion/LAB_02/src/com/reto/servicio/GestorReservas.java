package com.reto.servicio;

import com.reto.modelo.Pista;
import com.reto.modelo.Reserva;
import com.reto.modelo.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Servicio encargado de gestionar el catálogo de pistas deportivas y el ciclo de vida
 * de las reservas realizadas por los usuarios (consulta de disponibilidad, creación,
 * cancelación y cálculo del gasto acumulado).
 *
 * @author Equipo Reto 1DAM
 * @version 1.0
 */
public class GestorReservas {

    /** Número máximo de reservas permitidas por usuario en un mismo día. */
    public static final int MAX_RESERVAS_DIA = 2;

    /** Lista interna de pistas deportivas disponibles en el polideportivo. */
    private final List<Pista> pistas = new ArrayList<>();

    /** Lista interna de reservas activas registradas en el sistema. */
    private final List<Reserva> reservas = new ArrayList<>();

    /**
     * Inicializa el gestor cargando las pistas deportivas predeterminadas del polideportivo.
     */
    public GestorReservas() {
        pistas.add(new Pista(1, "Pádel", 8.0));
        pistas.add(new Pista(2, "Pádel", 8.0));
        pistas.add(new Pista(3, "Frontón", 5.5));
        pistas.add(new Pista(4, "Tenis", 0.0));
    }

    /**
     * Devuelve una vista de solo lectura con todas las pistas disponibles.
     *
     * @return Lista inmodificable de objetos {@link Pista}.
     */
    public List<Pista> listarPistas() {
        return Collections.unmodifiableList(pistas);
    }

    /**
     * Busca una pista deportiva a partir de su identificador único.
     *
     * @param id Identificador numérico de la pista a buscar.
     * @return La {@link Pista} correspondiente si existe, o {@code null} en caso contrario.
     */
    public Pista buscarPista(int id) {
        for (Pista p : pistas) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    /**
     * Calcula las franjas horarias disponibles para una pista en una fecha determinada.
     * Si la fecha indicada es anterior al día actual, devuelve una lista vacía.
     *
     * @param pista Pista deportiva cuya disponibilidad se desea consultar.
     * @param fecha Fecha para la que se buscan horas libres.
     * @return Lista de horas enteras (en formato 24h) disponibles para reservar.
     */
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
     * Registra una nueva reserva para un usuario en la pista, fecha y hora especificadas,
     * siempre que la franja esté libre y el usuario no supere el límite diario.
     *
     * @param usuario Usuario autenticado que realiza la reserva.
     * @param idPista Identificador de la pista deportiva a reservar.
     * @param fecha   Fecha de la reserva (no puede ser anterior a hoy).
     * @param hora    Hora de inicio de la reserva dentro del horario del polideportivo.
     * @return La {@link Reserva} creada si la operación tiene éxito, o {@code null} si la pista
     *         ya está ocupada en ese horario o el usuario alcanzó {@value #MAX_RESERVAS_DIA} reservas ese día.
     * @throws IllegalStateException    Si {@code usuario} es {@code null} (no hay sesión iniciada).
     * @throws IllegalArgumentException Si la pista no existe, la fecha es pasada o la hora está fuera de rango.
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

    /**
     * Obtiene todas las reservas activas asociadas a un usuario concreto.
     *
     * @param usuario Usuario titular de las reservas a consultar.
     * @return Lista de objetos {@link Reserva} pertenecientes al usuario.
     */
    public List<Reserva> reservasDe(Usuario usuario) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getUsuario() == usuario) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    /**
     * Cancela y elimina una reserva existente si pertenece al usuario indicado.
     *
     * @param usuario   Usuario que solicita la cancelación.
     * @param idReserva Identificador único de la reserva a cancelar.
     * @return {@code true} si la reserva fue encontrada y eliminada; {@code false} en caso contrario.
     */
    public boolean cancelarReserva(Usuario usuario, int idReserva) {
        for (Reserva r : reservas) {
            if (r.getId() == idReserva && r.getUsuario() == usuario) {
                reservas.remove(r);
                return true;
            }
        }
        return false;
    }

    /**
     * Calcula el importe económico total de todas las reservas activas de un usuario.
     *
     * @param usuario Usuario cuyo gasto total se desea calcular.
     * @return Suma en euros del precio de todas las reservas del usuario.
     */
    public double gastoTotal(Usuario usuario) {
        double total = 0;
        for (Reserva r : reservasDe(usuario)) {
            total += r.getPrecio();
        }
        return total;
    }

    /**
     * Comprueba si una pista ya tiene una reserva registrada en una fecha y hora concretas.
     *
     * @param pista Pista deportiva a verificar.
     * @param fecha Fecha a verificar.
     * @param hora  Hora a verificar.
     * @return {@code true} si existe una reserva coincidente; {@code false} si está libre.
     */
    private boolean estaOcupada(Pista pista, LocalDate fecha, int hora) {
        for (Reserva r : reservas) {
            if (r.ocupa(pista, fecha, hora)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Cuenta cuántas reservas tiene un usuario en una fecha determinada.
     *
     * @param usuario Usuario a consultar.
     * @param fecha   Fecha en la que se cuentan las reservas.
     * @return Número total de reservas del usuario en esa fecha.
     */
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