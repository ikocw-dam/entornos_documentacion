package com.reto.modelo;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa una reserva de una pista deportiva realizada por un usuario
 * para una fecha y franja horaria concretas.
 *
 * @author Equipo Reto 1DAM
 * @version 1.0
 */
public class Reserva {

    /** Hora de apertura del polideportivo (primera franja horaria reservable). */
    public static final int HORA_APERTURA = 9;

    /** Hora de cierre del polideportivo (límite superior exclusivo de reserva). */
    public static final int HORA_CIERRE = 21;

    /** Contador interno utilizado para asignar identificadores autoincrementales a cada reserva. */
    private static int siguienteId = 1;

    /** Identificador numérico único de la reserva. */
    private final int id;

    /** Usuario titular que realiza la reserva. */
    private final Usuario usuario;

    /** Pista deportiva reservada. */
    private final Pista pista;

    /** Fecha para la que se efectúa la reserva. */
    private final LocalDate fecha;

    /** Hora de inicio de la reserva en formato de 24 horas. */
    private final int hora;

    /**
     * Crea una nueva reserva validando que los parámetros no sean nulos y que
     * la hora esté comprendida dentro del horario de apertura del polideportivo.
     *
     * @param usuario Usuario que realiza la reserva; no puede ser {@code null}.
     * @param pista   Pista deportiva reservada; no puede ser {@code null}.
     * @param fecha   Fecha de la reserva; no puede ser {@code null}.
     * @param hora    Hora de inicio (entre {@value #HORA_APERTURA} y {@code HORA_CIERRE - 1}).
     * @throws NullPointerException     Si {@code usuario}, {@code pista} o {@code fecha} son {@code null}.
     * @throws IllegalArgumentException Si la {@code hora} está fuera del horario permitido.
     */
    public Reserva(Usuario usuario, Pista pista, LocalDate fecha, int hora) {
        this.usuario = Objects.requireNonNull(usuario, "usuario");
        this.pista = Objects.requireNonNull(pista, "pista");
        this.fecha = Objects.requireNonNull(fecha, "fecha");
        if (hora < HORA_APERTURA || hora >= HORA_CIERRE) {
            throw new IllegalArgumentException(
                    "La hora debe estar entre " + HORA_APERTURA + " y " + (HORA_CIERRE - 1) + ": " + hora);
        }
        this.hora = hora;
        this.id = siguienteId++;
    }

    /**
     * Devuelve el identificador único de la reserva.
     *
     * @return El identificador numérico de la reserva.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el usuario titular de la reserva.
     *
     * @return El objeto {@link Usuario} asociado a la reserva.
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Devuelve la pista deportiva reservada.
     *
     * @return El objeto {@link Pista} reservado.
     */
    public Pista getPista() {
        return pista;
    }

    /**
     * Devuelve la fecha programada de la reserva.
     *
     * @return La fecha ({@link LocalDate}) de la reserva.
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Devuelve la hora de inicio de la reserva.
     *
     * @return La hora en formato 24h.
     */
    public int getHora() {
        return hora;
    }

    /**
     * Obtiene el importe de la reserva según la tarifa por hora de la pista.
     *
     * @return El precio de la reserva en euros.
     */
    public double getPrecio() {
        return pista.getPrecioHora();
    }

    /**
     * Comprueba si esta reserva coincide en pista, fecha y hora con los datos indicados.
     *
     * @param otraPista Pista a comprobar.
     * @param otraFecha Fecha a comprobar.
     * @param otraHora  Hora a comprobar.
     * @return {@code true} si la reserva ocupa exactamente esa pista, fecha y hora;
     *         {@code false} en caso contrario.
     */
    public boolean ocupa(Pista otraPista, LocalDate otraFecha, int otraHora) {
        return pista.getId() == otraPista.getId() && fecha.equals(otraFecha) && hora == otraHora;
    }

    /**
     * Devuelve una representación textual resumida de la reserva con su identificador,
     * deporte, número de pista, fecha y hora.
     *
     * @return Cadena descriptiva de la reserva.
     */
    @Override
    public String toString() {
        return "#" + id + " · " + pista.getDeporte() + " (pista " + pista.getId() + ") · "
                + fecha + " a las " + hora + ":00";
    }
}