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

public abstract class Objeto implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
 
    public Objeto(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract int getValorOro();
}
