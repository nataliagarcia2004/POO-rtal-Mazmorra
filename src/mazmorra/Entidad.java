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
public abstract class Entidad implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private int salud;
    private final int saludMax;
    private final int fuerza;
    private final int destreza;
    private final int habilidadMagica;

    private Casilla casilla;

    protected Entidad(String nombre, int saludMax, int salud,
            int fuerza, int destreza, int habilidadMagica) {

        if (saludMax <= 0 || salud < 0 || salud > saludMax) {
            throw new IllegalArgumentException(
                    "Valores de salud incorrectos");
        }

        this.nombre = nombre;
        this.saludMax = saludMax;
        this.salud = salud;
        this.fuerza = fuerza;
        this.destreza = destreza;
        this.habilidadMagica = habilidadMagica;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSalud() {
        return salud;
    }

    public int getSaludMax() {
        return saludMax;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getHabilidadMagica() {
        return habilidadMagica;
    }

    public Casilla getCasilla() {
        return casilla;
    }

    void setCasilla(Casilla nueva) {
        if (casilla == nueva) {
            return;
        }

        if (nueva != null
                && (!nueva.esTransitable()
                || !nueva.estaLibre())) {

            throw new IllegalArgumentException(
                    "Casilla no disponible");
        }

        if (casilla != null) {
            casilla.setOcupante(null);
        }

        casilla = nueva;

        if (casilla != null) {
            casilla.setOcupante(this);
        }
    }

    public void recibirDanio(int danio) {
        if (danio < 0) {
            throw new IllegalArgumentException(
                    "El danio no puede ser negativo");
        }

        salud = Math.max(0, salud - danio);
    }

    protected void recuperarSalud(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }

        salud += Math.min(cantidad, saludMax - salud);
    }

    public boolean estaVivo() {
        return salud > 0;
    }

    public abstract int getProteccion();
}
