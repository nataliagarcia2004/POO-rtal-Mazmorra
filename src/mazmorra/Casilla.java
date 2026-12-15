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

    public Casilla(int x, int y, boolean obstaculo) {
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
}
