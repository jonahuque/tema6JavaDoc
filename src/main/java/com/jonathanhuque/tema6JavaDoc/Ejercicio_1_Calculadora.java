package com.jonathanhuque.tema6JavaDoc;





 // Java Doc correcto

/**
 * Clase que proporciona operaciones matemáticas básicas.
 *
 * @author Germán Gascón
 */
public class Ejercicio_1_Calculadora {

    /**
     * Suma dos números enteros.
     *
     * @param a primer número
     * @param b segundo número
     * @return resultado de la suma
     */
    public int sumar(int a, int b) {
        return a + b;
    }

    /**
     * Divide dos números enteros.
     *
     * @param a dividendo
     * @param b divisor
     * @return resultado de la división
     * @throws ArithmeticException si el divisor es cero
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("División por cero");
        }
        return a / b;
    }
}