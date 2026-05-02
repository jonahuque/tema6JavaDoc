package com.jonathanhuque.tema6JavaDoc;
import net.datafaker.Faker;
import java.util.Random;



/**
 * Simula un partido de fútbol simplificado.
 */
public class Partido {
    private Equipo equipoA;
    private Equipo equipoB;
    private Pelota pelota;
    private Narrador narrador;
    private Random random;

    /**
     * Constructor del partido
     */

    public Partido(){
        this.random = new Random();
        this.narrador = new Narrador();

        equipoA = new Equipo("Equipo A", generarJugadores());
        equipoB = new Equipo("Equipo B", generarJugadores());

        if(random.nextBoolean()){
            pelota = new Pelota(equipoA,0);
        }else{
            pelota = new Pelota(equipoB,0);
        }
    }
    /**
     * Genera jugadores aleatorios
     *
     * @return array de jugadores
     */
    private Jugador[] generarJugadores(){
        Faker faker = new Faker();
        Jugador[] jugadores = new Jugador[11];
        for(int i = 0; i < 11; i++){
            jugadores[i] = new Jugador(i+1,faker.name().fullName(), random.nextInt(101),random.nextInt(101),
                            random.nextInt(101),random.nextInt(101),random.nextInt(101) );
        }
        return jugadores;
    }
    /**
     * Inicia la simulación del partido
     *
     * @throws InterruptedException si se interrumpe la pausa entre jugadas
     */

    public void jugar() throws InterruptedException{
        long inicio = System.currentTimeMillis();

        while(System.currentTimeMillis()-inicio<1000){
            ejecutarAccion();
            Thread.sleep(2000);
        }
        narrador.narrar("Resultado final: " + equipoA.getNombreEquipo() + " " + equipoA.getGoles() +
                        equipoB.getGoles() + " " + equipoB.getNombreEquipo());
    }
    /**
     * Ejecuta una acción aleatoria
     */
    private void ejecutarAccion(){
        int accion = random.nextInt(3);
        switch (accion){
            case 0 -> pase();
            case 1 -> regate();
            case 2 -> tiro();
        }
    }
    private void pase() {
        narrador.narrar("Pase realizado correctamente.");
        avanzarBalon();
    }

    private void regate() {
        narrador.narrar("Regate exitoso.");
        avanzarBalon();
    }
    private void tiro() {
        if (pelota.getIndiceJugador() >= 7) {
            boolean gol = random.nextBoolean();

            if (gol) {
                pelota.getEquipoActual().marcarGol();
                narrador.narrar("¡¡GOOOOL!!");
                cambiarPosesion();
            } else {
                narrador.narrar("Parada del portero.");
                cambiarPosesion();
            }
        }
    }

    private void avanzarBalon() {
        if (pelota.getIndiceJugador() < 10) {
            pelota.setIndiceJugador(pelota.getIndiceJugador() + 1);
        }
    }

    private void cambiarPosesion() {
        if (pelota.getEquipoActual() == equipoA) {
            pelota.setEquipoActual(equipoB);
        } else {
            pelota.setEquipoActual(equipoA);
        }

        pelota.setIndiceJugador(0);
    }







}
