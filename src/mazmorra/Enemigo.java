/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
// TODO: Clase provisional que completara la persona 3.
// Pendiente de incorporar arma, movimiento,
// ataque y activaciones del enemigo.

public class Enemigo extends Entidad {

    private static final long serialVersionUID = 1L;

    private final TipoEnemigo tipo;
    private final int armadura;
    private final int activacionesPorTurno;

    public Enemigo(TipoEnemigo tipo, Casilla casilla) {

        this(tipo, tipo == TipoEnemigo.TROLL ? 4 : 2,
                casilla);
    }

    public Enemigo(TipoEnemigo tipo, int salud,
            Casilla casilla) {

        super(tipo.name(),
                tipo == TipoEnemigo.TROLL ? 4 : 2,
                salud, 1, 1, 1);

        this.tipo = tipo;

        this.armadura = tipo == TipoEnemigo.TROLL ? 2
                : tipo == TipoEnemigo.REVENANT ? 0 : 1;

        this.activacionesPorTurno =
                tipo == TipoEnemigo.TROLL ? 2 : 1;

        setCasilla(casilla);
    }

    public TipoEnemigo getTipo() {
        return tipo;
    }

    @Override
    public int getProteccion() {
        return armadura;
    }

    public int getActivacionesPorTurno() {
        return activacionesPorTurno;
    }
}

