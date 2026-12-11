package com.reto.modelo;

import java.time.LocalDate;
import java.util.Objects;

public class Reserva {

    public static final int HORA_APERTURA = 9;

    public static final int HORA_CIERRE = 21;

    private static int siguienteId = 1;

    private final int id;
    private final Usuario usuario;
    private final Pista pista;
    private final LocalDate fecha;
    private final int hora;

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

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Pista getPista() {
        return pista;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getHora() {
        return hora;
    }

    public double getPrecio() {
        return pista.getPrecioHora();
    }

    public boolean ocupa(Pista otraPista, LocalDate otraFecha, int otraHora) {
        return pista.getId() == otraPista.getId() && fecha.equals(otraFecha) && hora == otraHora;
    }

    @Override
    public String toString() {
        return "#" + id + " · " + pista.getDeporte() + " (pista " + pista.getId() + ") · "
                + fecha + " a las " + hora + ":00";
    }
}
