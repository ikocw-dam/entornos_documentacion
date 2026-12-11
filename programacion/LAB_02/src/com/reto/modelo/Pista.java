package com.reto.modelo;

import java.util.Locale;

/**
 * Representa una pista deportiva disponible para su reserva en el polideportivo.
 * Cada pista cuenta con un identificador único, el deporte asociado y una tarifa por hora.
 *
 * @author Equipo Reto 1DAM
 * @version 1.0
 */
public class Pista {

    /** Identificador numérico único de la pista. */
    private final int id;

    /** Nombre del deporte practicado en la pista (por ejemplo, pádel, tenis o fútbol sala). */
    private final String deporte;

    /** Tarifa de alquiler de la pista expresada en euros por hora. */
    private final double precioHora;

    /**
     * Construye una nueva instancia de {@code Pista} validando sus datos básicos.
     *
     * @param id         Identificador único de la pista; debe ser mayor que cero.
     * @param deporte    Nombre del deporte asociado; no puede ser {@code null} ni estar en blanco.
     * @param precioHora Precio por hora en euros; no puede ser negativo.
     * @throws IllegalArgumentException Si el {@code id} no es positivo, el {@code deporte}
     *                                  es nulo o está vacío, o el {@code precioHora} es negativo.
     */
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

    /**
     * Devuelve el identificador único de la pista.
     *
     * @return El identificador numérico de la pista.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el nombre del deporte asociado a la pista.
     *
     * @return El deporte de la pista.
     */
    public String getDeporte() {
        return deporte;
    }

    /**
     * Devuelve el precio de reserva por hora de la pista.
     *
     * @return El precio por hora en euros.
     */
    public double getPrecioHora() {
        return precioHora;
    }

    /**
     * Devuelve una representación textual formateada de la pista con su identificador,
     * deporte y precio por hora en formato español.
     *
     * @return Cadena con la información resumida de la pista.
     */
    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("es-ES"), "Pista %d · %s · %.2f €/h", id, deporte, precioHora);
    }
}