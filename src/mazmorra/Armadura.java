/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
public class Armadura extends Objeto {

    private static final long serialVersionUID = 1L;

    private final int poderProteccion;

    public Armadura(String nombre, int poderProteccion) {
        super(nombre);

        if (poderProteccion < 0) {
            throw new IllegalArgumentException(
                    "La proteccion no puede ser negativa");
        }

        this.poderProteccion = poderProteccion;
    }

    public int getPoderProteccion() {
        return poderProteccion;
    }

    @Override
    public int getValorOro() {
        return poderProteccion;
    }
}
