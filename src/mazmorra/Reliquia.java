/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
public class Reliquia extends Objeto {

    private static final long serialVersionUID = 1L;

    public Reliquia(String nombre) {
        super(nombre);
    }

    @Override
    public int getValorOro() {
        return 100;
    }
}
