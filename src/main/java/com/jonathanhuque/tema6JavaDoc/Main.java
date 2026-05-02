package com.jonathanhuque.tema6JavaDoc;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/**
 * Clase principal de ejecución.
 */
public class Main {

    /**
     * Método principal.
     *
     * @param args argumentos de entrada
     * @throws InterruptedException si ocurre una interrupción
     */
    public static void main(String[] args) throws InterruptedException {
        Partido partido = new Partido();
        partido.jugar();
    }
}
