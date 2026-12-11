package com.reto.app;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Proporciona utilidades para la lectura y validación de datos introducidos por
 * consola.
 *
 * @author Jon Alzaga
 * @version 1.0
 */
public final class Teclado {

    /**
     * Formato de fecha estándar empleado en la entrada y salida por consola
     * ({@code dd/MM/yyyy}).
     */
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Teclado() {
        // Clase de utilidades: no se crean objetos.
    }

    /**
     * Solicita y lee un número entero por consola hasta que se introduce un valor
     * válido dentro del rango indicado.
     *
     * @param sc      flujo de entrada {@code Scanner} desde el que se leen las líneas
     *                (no debe ser {@code null}).
     * @param mensaje texto que se muestra por consola antes de cada lectura.
     * @param min     límite inferior permitido (incluido).
     * @param max     límite superior permitido (incluido); debe ser mayor o igual
     *                que {@code min}.
     * @return el primer número entero introducido que cumple
     *         {@code min <= n <= max}. Si el usuario escribe texto no numérico o un
     *         número fuera del rango, muestra un aviso y vuelve a solicitarlo.
     * @throws IllegalArgumentException si {@code min > max} (rango vacío).
     */
    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Rango vacío: " + min + " > " + max);
        }
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(linea);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // Texto no numérico: se trata igual que un número fuera del rango.
            }
            System.out.println("Escribe un número entre " + min + " y " + max + ".");
        }
    }

    /**
     * Solicita y lee una línea de texto por consola eliminando los espacios en
     * blanco al inicio y al final.
     *
     * @param sc      flujo de entrada {@code Scanner} desde el que se lee la línea
     *                (no debe ser {@code null}).
     * @param mensaje texto que se muestra por consola antes de la lectura.
     * @return la cadena introducida sin espacios iniciales ni finales; puede ser una
     *         cadena vacía ({@code ""}) si el usuario pulsa Intro sin escribir nada.
     */
    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    /**
     * Solicita y lee una fecha por consola hasta que se introduce un valor válido
     * con el formato {@code dd/MM/yyyy}.
     *
     * @param sc      flujo de entrada {@code Scanner} desde el que se leen las líneas
     *                (no debe ser {@code null}).
     * @param mensaje texto que se muestra por consola antes de cada lectura.
     * @return el objeto {@link LocalDate} correspondiente a la fecha introducida. Si
     *         el formato es incorrecto o la fecha no existe en el calendario,
     *         muestra un aviso y vuelve a solicitarla.
     */
    public static LocalDate leerFecha(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(sc.nextLine().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa el formato dd/mm/aaaa, por ejemplo 27/11/2026.");
            }
        }
    }
}