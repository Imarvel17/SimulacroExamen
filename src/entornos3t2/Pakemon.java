/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entornos3t2;

/**
 *
 * Esta es la clase pakemon donde se definen sus atributos y métodos
 *
 * @author Isabel Martín Velasco
 * @version 1.0
 * @see "https://github.com/PacoIESJM/ExamDistancia.git"
 */
public class Pakemon {

    private String nombreJugador;
    /**
     * nombre del jugador, se pide al crear el juego
     */
    private boolean juegoPasado;
    /**
     * indica si se ha pasado el juego o aún no
     */
    private int pakemonCapturados;
    /**
     * indica los pakemon que tiene el jugador en su poder
     */
    private int pakeballs;

    /**
     * disponibles para capturar pakemons
     * @param nombreIn
     */
    public Pakemon(String nombreIn) {
        if (nombreIn.equals("")) {
            this.nombreJugador = "Vago/a";
        } else {
            this.nombreJugador = nombreIn;
        }
        this.juegoPasado = false;
        this.pakemonCapturados = 0;
    }

    /**
     * Este método es para capturar pokemóns
     * @param nombrePakemon
     * @return 
     */
    public boolean capturarPakemon(String nombrePakemon) {
        if (this.pakeballs == 0) {
            System.out.println("No se puede capturar");
            return false;
        } else if (nombrePakemon.equals("Mew")) {
            System.out.println("Casi imposible, majo");
            return false;
        } else {
            System.out.println("¡Capturado!");
            this.pakeballs--;
            return true;

        }
    }

    /**
     * Este método es para agregar pakeballs al atributo pakeballs
     */
    public void cogerPakeball() {
        this.pakeballs++;
        System.out.println("Se ha encontrado una Pakeball");
    }

    /**
     * Este método es para decir si has ganado o no
     */
    public String decirClaveFinal(int claveFin) {
        if (claveFin == 1223424345) {
            return "¡Has ganado!";
        } else {
            return "¡Chicos, hay que estudiar más!";
        }
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }

    public boolean isJuegoPasado() {
        return juegoPasado;
    }

    public void setJuegoPasado(boolean juegoPasado) {
        this.juegoPasado = juegoPasado;
    }

    public int getPakemonCapturados() {
        return pakemonCapturados;
    }

    public void setPakemonCapturados(int pakemonCapturados) {
        this.pakemonCapturados = pakemonCapturados;
    }

    public int getPakeballs() {
        return pakeballs;
    }

    public void setPakeballs(int pakeballs) {
        this.pakeballs = pakeballs;
    }

}
