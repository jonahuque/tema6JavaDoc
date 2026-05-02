package com.jonathanhuque.tema6JavaDoc;


/**
 * Representa la posesion del balón
 */
public class Pelota {
    private Equipo equipoActual;
    private int indiceJugador;

    /**
     * Constructor de pelota
     *
     * @param equipoActual equipo en posesion
     * @param indiceJugador jugador que posee el balon
     */
    public Pelota(Equipo equipoActual, int indiceJugador) {
        this.equipoActual = equipoActual;
        this.indiceJugador = indiceJugador;
    }
    public Equipo getEquipoActual() {
        return equipoActual;
    }
    public void setEquipoActual(Equipo equipoActual) {
        this.equipoActual = equipoActual;
    }
    public int getIndiceJugador() {
        return indiceJugador;
    }
    public void setIndiceJugador(int indiceJugador) {
        this.indiceJugador = indiceJugador;
    }
}
