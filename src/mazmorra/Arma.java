/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */

// TODO: Clase provisional que completara la persona 2.
// Incluye los atributos y metodos necesarios para Personaje.
public abstract class Arma extends Objeto {

    private static final long serialVersionUID = 1L;

    private final int poderAtaque;
    private final int valorCritico;
    private final int pifiasMaximas;

    private int pifiasActuales;
    private boolean rota;

    protected Arma(String nombre, int poderAtaque,
            int valorCritico, int pifiasMaximas, boolean rota) {

        super(nombre);

        this.poderAtaque = poderAtaque;
        this.valorCritico = valorCritico;
        this.pifiasMaximas = pifiasMaximas;
        this.pifiasActuales = 0;
        this.rota = rota;
    }

    public int getPoderAtaque() {
        return poderAtaque;
    }

    public int getValorCritico() {
        return valorCritico;
    }

    public int getPifiasMaximas() {
        return pifiasMaximas;
    }

    public int getPifiasActuales() {
        return pifiasActuales;
    }

    public boolean isRota() {
        return rota;
    }

    protected void setRota(boolean rota) {
        this.rota = rota;
    }

    @Override
    public int getValorOro() {

        if (rota) {
            return poderAtaque / 2;
        }

        return poderAtaque;
    }

    public abstract Resultado calcularResultado(
            Entidad atacante, Entidad objetivo);

    public abstract void registrarPifias(int numPifias);

    public abstract boolean recargar(Municion m);
}
