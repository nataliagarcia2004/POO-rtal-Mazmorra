/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Natalia Garcia
 */
// TODO: Clase provisional que completara la persona 3.
// Creada para implementar la accion buscar de Personaje.

public class Contenedor implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final Casilla casilla;

    private final List<Objeto> objetos;

    public Contenedor(String nombre, Casilla casilla) {

        if (casilla == null
                || !casilla.esTransitable()
                || !casilla.estaLibre()) {

            throw new IllegalArgumentException(
                    "Casilla no disponible");
        }

        this.nombre = nombre;
        this.casilla = casilla;
        this.objetos = new ArrayList<>();

        casilla.setContenedor(this);
    }

    public String getNombre() {
        return nombre;
    }

    public Casilla getCasilla() {
        return casilla;
    }

    public boolean agregarObjeto(Objeto o) {

        if (o == null || objetos.contains(o)) {
            return false;
        }

        objetos.add(o);

        return true;
    }

    public List<Objeto> vaciarObjetos() {

        List<Objeto> copia = new ArrayList<>(objetos);

        objetos.clear();

        return copia;
    }
}
