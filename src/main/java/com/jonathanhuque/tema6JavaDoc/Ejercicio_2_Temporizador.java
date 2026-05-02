package com.jonathanhuque.tema6JavaDoc;

/**
 * Clase que representa un temporizador medido en segundos.
 *
 * Permite incrementar, reiniciar y consultar el tiempo acumulado.
 *
 * @author TuNombre
 * @version 1.0
 */
public class Ejercicio_2_Temporizador {

    /**
     * Cantidad actual de segundos.
     */
    private int segundos;

    /**
     * Constructor del temporizador.
     *
     * @param segundosIniciales valor inicial en segundos
     */
    public Ejercicio_2_Temporizador(int segundosIniciales) {
        this.segundos = segundosIniciales;
    }

    /**
     * Incrementa el tiempo del temporizador.
     *
     * @param segundosExtra segundos a añadir
     * @throws IllegalArgumentException si el valor es negativo
     */
    public void incrementar(int segundosExtra) {
        if (segundosExtra < 0) {
            throw new IllegalArgumentException("No se permiten valores negativos");
        }
        segundos += segundosExtra;
    }

    /**
     * Reinicia el temporizador a cero.
     */
    public void reiniciar() {
        segundos = 0;
    }

    /**
     * Obtiene el tiempo actual.
     *
     * @return segundos actuales
     */
    public int getSegundos() {
        return segundos;
    }
}