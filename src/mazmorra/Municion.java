/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
public class Municion extends Objeto {

    private static final long serialVersionUID = 1L;

    private int cantidad;
    private final TipoMunicion tipo;

    public Municion(String nombre, TipoMunicion tipo, int cantidad) {
        super(nombre);

        if (tipo == null) {
            throw new IllegalArgumentException(
                    "El tipo de municion no puede ser nulo");
        }

        if (cantidad < 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa");
        }

        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public TipoMunicion getTipo() {
        return tipo;
    }

    @Override
    public int getValorOro() {
        return cantidad;
    }

    public boolean consumirUnidad() {
        if (cantidad > 0) {
            cantidad--;
            return true;
        }

        return false;
    }
}
