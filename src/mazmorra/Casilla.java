/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

import java.io.Serializable;

/**
 *
 * @author Natalia Garcia
 */
// TODO: Clase provisional pendiente de completar por la persona 3.
// Creada para permitir el desarrollo de Entidad y Personaje.
public class Casilla implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int x;
    private final int y;
    private boolean obstaculo;

    private Entidad ocupante;
    private Contenedor contenedor;

    public Casilla(int x, int y, boolean obstaculo) {

        if (x < 0 || x >= 8 || y < 0 || y >= 8) {
            throw new IllegalArgumentException(
                    "Coordenadas fuera del tablero");
        }

        this.x = x;
        this.y = y;
        this.obstaculo = obstaculo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Entidad getOcupante() {
        return ocupante;
    }

    public Contenedor getContenedor() {
        return contenedor;
    }

    public boolean esTransitable() {
        return !obstaculo;
    }

    public boolean estaLibre() {
        return ocupante == null && contenedor == null;
    }

    public int distanciaA(Casilla otra) {
        return Math.abs(x - otra.x)
                + Math.abs(y - otra.y);
    }

    void setOcupante(Entidad ocupante) {
        this.ocupante = ocupante;
    }

    void setContenedor(Contenedor contenedor) {
        this.contenedor = contenedor;
    }
}
