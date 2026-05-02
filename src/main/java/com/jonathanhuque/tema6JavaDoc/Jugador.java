package com.jonathanhuque.tema6JavaDoc;
/**
 * Representa un Jugador de Futbol
 *
 * Cada jugador tiene habilidades especificas
 * utilizadas durante la simulacion
 *
 * @author Jonahuque
 * @version 1.0
 */
public class Jugador {
    private int dorsal;
    private String nombreJugador;
    private int portero;
    private int defensa;
    private int regate;
    private int pase;
    private int tiro;


    /**
     * Constructor de jugador.
     *
     * @param dorsal numero de jugador
     * @param nombreJugador nombre y apellido
     * @param portero habilidad de portero
     * @param defensa habilidad de defensa
     * @param regate habilidad de regate
     * @param pase habilidad de paso
     * @param tiro habilidad de tiro
     */

    public Jugador(int dorsal, String nombreJugador, int portero, int defensa, int regate, int pase, int tiro){
        this.dorsal=dorsal;
        this.nombreJugador=nombreJugador;
        this.portero=portero;
        this.defensa=defensa;
        this.regate=regate;
        this.pase=pase;
        this.tiro=tiro;
    }

    public int getDorsal() {
        return dorsal;
    }
    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;

    }
    public String getNombreJugador() {
        return nombreJugador;
    }
    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }
    public int getPortero() {
        return portero;
    }
    public void setPortero(int portero) {
        this.portero = portero;
    }
    public int getDefensa() {
        return defensa;
    }
    public void setDefensa(int defensa) {
        this.defensa = defensa;

    }
    public int getRegate() {
        return regate;

    }
    public void setRegate(int regate) {
        this.regate = regate;
    }
    public int getPase() {
        return pase;
    }
    public void setPase(int pase) {
        this.pase = pase;
    }
    public int getTiro() {
        return tiro;
    }
    public void setTiro(int tiro) {
        this.tiro = tiro;
    }
}
