package com.jonathanhuque.tema6JavaDoc;

/**
 * Representa al Equipo de futbol
 */


public class Equipo {
    private String nombreEquipo;
    private Jugador[] jugadores;
    private int goles;


    /**
     * Constructor del equipo
     *
     * @param nombreEquipo nombre del equipo
     * @param jugadores son los jugadores del equipo
     */

    public Equipo(String nombreEquipo, Jugador[] jugadores) {
        this.nombreEquipo = nombreEquipo;
        this.jugadores = jugadores;
        this.goles = 0;
    }
    public String getNombreEquipo() {
        return nombreEquipo;
    }
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }
    public Jugador[] getJugadores() {
        return jugadores;
    }
    public void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }
    public int getGoles() {
        return goles;
    }
    public void setGoles(int goles) {
        this.goles = goles;
    }

    /**
     * Método para incremetar los goles marcados
     */

    public void marcarGol(){
        goles++;
    }





}
