package tresenraya.modelo;

import java.awt.Color;

/**
 * Creamos la clase que representa a un jugador del juego
 */
public class Jugador {
    private String nombre;
    private char simbolo;
    private int victorias;
    private Color color; //La clase color, es descargada de java.awt.color

    /**
     * Constructor del jugador
     * @param nombre Nombre del jugador
     * @param simbolo Símbolo del jugador ('X' u 'O')
     * @param color Color para representar al jugador en la interfaz
     */

    public Jugador(String nombre, char simbolo, Color color) {
        this.nombre = nombre;
        this.simbolo = simbolo;
        this.victorias = 0;
        this.color = color;
    }

    /**
     * Obtenemos el nombre el jugador (metodo get)
     * @return Nombre del jugador
     */
    public String getNombre(){
        return nombre;
    }

    /**
     * Obtiene el símbolo del jugador
     * @return Símbolo ('X' u 'O')
     */
    public char getSimbolo() {
        return simbolo;
    }

    /**
     * Obtiene la cantidad de victorias del jugador
     * @return Cantidad de victorias
     */

    public int getVictorias(){
        return victorias;
    }

    /**
     * Incrementa el contador de victorias del jugador
     */

    public void incrementarVictorias(){
        victorias++;
    }

    /**
     * Reinicia el contador de victorias a cero
     */

    public void reiniciarVictorias() {
        victorias = 0;
    }

    /**
     * Obtiene el color asociado al jugador
     * @return Color del jugador
     */
    public Color getColor() {
        return color;
    }

    /**
     * Establece un nuevo nombre para el jugador
     * @param nombre Nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Metodo toString otorga un identificador para cada objeto, con este override
     * cambiamos a uno más entendible
     * @return nombre (X o Y) y victorias
     */
    @Override
    public String toString() {
        return nombre + " (" + simbolo + ") - Victorias: " + victorias;
    }

}
