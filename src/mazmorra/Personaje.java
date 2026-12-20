/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Natalia Garcia
 */
public class Personaje extends Entidad {

    private static final long serialVersionUID = 1L;

    private int energia;
    private final int energiaMax;

    private int mana;
    private final int manaMax;

    private int puntos;
    private int accionesRestantes;
    private boolean equipamientoInicialRealizado;

    private final List<Objeto> inventario;

    private Armadura armadura;
    private Arma manoDerecha;
    private Arma manoIzquierda;

    public Personaje(String nombre, int saludMax, int salud,
            int fuerza, int destreza, int habilidadMagica,
            int energia, int mana) {

        super(nombre, saludMax, salud, fuerza,
                destreza, habilidadMagica);

        if (energia < 0 || mana < 0) {
            throw new IllegalArgumentException(
                    "La energia y el mana no pueden ser negativos");
        }

        this.energia = energia;
        this.energiaMax = energia;

        this.mana = mana;
        this.manaMax = mana;

        this.puntos = 0;
        this.accionesRestantes = estaVivo() ? 2 : 0;
        this.equipamientoInicialRealizado = false;

        this.inventario = new ArrayList<>();

        this.armadura = null;
        this.manoDerecha = null;
        this.manoIzquierda = null;
    }

    @Override
    public int getProteccion() {
        if (armadura == null) {
            return 0;
        }

        return armadura.getPoderProteccion();
    }

    public int getEnergia() {
        return energia;
    }

    public int getEnergiaMax() {
        return energiaMax;
    }

    public int getMana() {
        return mana;
    }

    public int getManaMax() {
        return manaMax;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getAccionesRestantes() {
        return accionesRestantes;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public Arma getManoDerecha() {
        return manoDerecha;
    }

    public Arma getManoIzquierda() {
        return manoIzquierda;
    }

    public void consumirEnergia(int cantidad) {
        if (cantidad < 0 || cantidad > energia) {
            throw new IllegalArgumentException(
                    "Cantidad de energia incorrecta");
        }

        energia -= cantidad;
    }

    public void consumirMana(int cantidad) {
        if (cantidad < 0 || cantidad > mana) {
            throw new IllegalArgumentException(
                    "Cantidad de mana incorrecta");
        }

        mana -= cantidad;
    }

    public List<Objeto> getInventario() {
        return new ArrayList<>(inventario);
    }

    public boolean agregarObjeto(Objeto o) {
        if (o == null || inventario.contains(o)) {
            return false;
        }

        inventario.add(o);

        return true;
    }

    public boolean tieneObjeto(Objeto o) {
        return inventario.contains(o);
    }

    public Municion buscarMunicion(TipoMunicion tipo) {
        for (Objeto o : inventario) {

            if (o instanceof Municion) {

                Municion m = (Municion) o;

                if (m.getTipo() == tipo
                        && m.getCantidad() > 0) {

                    return m;
                }
            }
        }

        return null;
    }

    public boolean equipar(Armadura a) {
        if (!puedeRealizarAccion()) {
            return false;
        }

        if (a == null || !tieneObjeto(a)) {
            return false;
        }

        if (armadura == a) {
            return false;
        }

        armadura = a;
        accionesRestantes--;

        return true;
    }

    private boolean colocarArma(Arma a, boolean derecha) {
        if (a == null || !tieneObjeto(a) || a.isRota()) {
            return false;
        }

        if (derecha) {

            if (manoDerecha == a) {
                return false;
            }

            if (manoIzquierda == a) {
                manoIzquierda = null;
            }

            manoDerecha = a;

        } else {

            if (manoIzquierda == a) {
                return false;
            }

            if (manoDerecha == a) {
                manoDerecha = null;
            }

            manoIzquierda = a;
        }

        return true;
    }

    public boolean equipar(Arma a, boolean manoDerecha) {
        if (!puedeRealizarAccion()
                || !colocarArma(a, manoDerecha)) {

            return false;
        }

        accionesRestantes--;

        return true;
    }

    public boolean equiparArmaInicial(Arma a) {
        if (equipamientoInicialRealizado
            || !estaVivo()
            || manoDerecha != null
            || manoIzquierda != null) {
            return false;
        }

        if (!colocarArma(a, true)) {
            return false;
        }

        equipamientoInicialRealizado = true;

        return true;
    }

    public void desequipar(Objeto o) {
        if (!puedeRealizarAccion() || o == null) {
            return;
        }

        if (armadura == o) {

            armadura = null;

        } else if (manoDerecha == o) {

            manoDerecha = null;

        } else if (manoIzquierda == o) {

            manoIzquierda = null;

        } else {

            return;
        }

        accionesRestantes--;
    }

    private Objeto[] getEquipoActivo() {
        return new Objeto[]{
            armadura,

            manoDerecha != null && !manoDerecha.isRota()
                    ? manoDerecha : null,

            manoIzquierda != null && !manoIzquierda.isRota()
                    ? manoIzquierda : null
        };
    }

    @Override
    public int getFuerza() {
        int total = super.getFuerza();

        for (Objeto o : getEquipoActivo()) {

            if (o instanceof ModificadorAtributos) {

                ModificadorAtributos m =
                        (ModificadorAtributos) o;

                total += m.getModificadorFuerza();
            }
        }

        return total;
    }

    @Override
    public int getDestreza() {
        int total = super.getDestreza();

        for (Objeto o : getEquipoActivo()) {

            if (o instanceof ModificadorAtributos) {

                ModificadorAtributos m =
                        (ModificadorAtributos) o;

                total += m.getModificadorDestreza();
            }
        }

        return total;
    }

    @Override
    public int getHabilidadMagica() {
        int total = super.getHabilidadMagica();

        for (Objeto o : getEquipoActivo()) {

            if (o instanceof ModificadorAtributos) {

                ModificadorAtributos m =
                        (ModificadorAtributos) o;

                total += m.getModificadorHabilidadMagica();
            }
        }

        return total;
    }

    public void iniciarTurno() {
        if (estaVivo()) {

            accionesRestantes = 2;

        } else {

            accionesRestantes = 0;
        }
    }

    private boolean puedeRealizarAccion() {
        return estaVivo() && accionesRestantes > 0;
    }

    public void descansar() {
        if (!puedeRealizarAccion()) {
            return;
        }

        energia = energiaMax;
        mana = manaMax;

        recuperarSalud(1);

        accionesRestantes--;
    }

    public boolean mover(Casilla destino) {
        Casilla origen = getCasilla();

        if (!puedeRealizarAccion()
                || origen == null
                || destino == null
                || origen.distanciaA(destino) != 1
                || !destino.esTransitable()
                || !destino.estaLibre()) {

            return false;
        }

        setCasilla(destino);

        accionesRestantes--;

        return true;
    }

    public void buscar(Contenedor c) {
        if (!puedeRealizarAccion()
                || c == null
                || getCasilla() == null
                || getCasilla().distanciaA(c.getCasilla()) != 1) {

            return;
        }

        List<Objeto> encontrados = c.vaciarObjetos();

        if (encontrados.isEmpty()) {
            return;
        }

        for (Objeto o : encontrados) {

            agregarObjeto(o);
        }

        accionesRestantes--;
    }

    public boolean recargarArma(Arma arma, Municion municion) {
        if (!puedeRealizarAccion()
                || arma == null
                || municion == null
                || !tieneObjeto(arma)
                || !tieneObjeto(municion)
                || arma.isRota()
                || municion.getCantidad() <= 0) {

            return false;
        }

        if (!arma.recargar(municion)) {
            return false;
        }

        accionesRestantes--;

        return true;
    }

    public Resultado atacar(Enemigo objetivo, Arma elegida) {
        if (!puedeRealizarAccion()
                || objetivo == null
                || elegida == null
                || !objetivo.estaVivo()
                || elegida.isRota()
                || !tieneObjeto(elegida)
                || (manoDerecha != elegida
                    && manoIzquierda != elegida)
                || getCasilla() == null
                || objetivo.getCasilla() == null) {

            return null;
        }

        Resultado resultado =
                elegida.calcularResultado(this, objetivo);

        if (resultado == null) {
            return null;
        }

        int danio = Math.max(0,
                resultado.numeroImpactos()
                - objetivo.getProteccion());

        objetivo.recibirDanio(danio);

        accionesRestantes--;

        if (elegida.isRota()) {

            if (manoDerecha == elegida) {
                manoDerecha = null;
            }

            if (manoIzquierda == elegida) {
                manoIzquierda = null;
            }
        }

        return resultado;
    }

    public int calcularPuntuacion() {
        puntos = 0;

        for (Objeto o : inventario) {

            puntos += o.getValorOro();
        }

        return puntos;
    }

    public boolean tieneReliquia() {
        for (Objeto o : inventario) {

            if (o instanceof Reliquia) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void recibirDanio(int danio) {
        super.recibirDanio(danio);

        if (!estaVivo()) {
            accionesRestantes = 0;
        }
    }
}