package com.reto.modelo;

import java.util.Locale;

public class Pista {

    private final int id;
    private final String deporte;
    private final double precioHora;

    public Pista(int id, String deporte, double precioHora) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo: " + id);
        }
        if (deporte == null || deporte.isBlank()) {
            throw new IllegalArgumentException("El deporte no puede estar vacío");
        }
        if (precioHora < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precioHora);
        }
        this.id = id;
        this.deporte = deporte;
        this.precioHora = precioHora;
    }

    public int getId() {
        return id;
    }

    public String getDeporte() {
        return deporte;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("es-ES"), "Pista %d · %s · %.2f €/h", id, deporte, precioHora);
    }
}
