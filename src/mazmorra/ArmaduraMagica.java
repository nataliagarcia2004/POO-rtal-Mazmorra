/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
public class ArmaduraMagica extends Armadura
        implements ModificadorAtributos {

    private static final long serialVersionUID = 1L;

    private final int modFuerza;
    private final int modDestreza;
    private final int modHabilidadMagica;

    public ArmaduraMagica(String nombre, int poderProteccion,
            int modFuerza, int modDestreza,
            int modHabilidadMagica) {

        super(nombre, poderProteccion);

        this.modFuerza = modFuerza;
        this.modDestreza = modDestreza;
        this.modHabilidadMagica = modHabilidadMagica;
    }

    @Override
    public int getModificadorFuerza() {
        return modFuerza;
    }

    @Override
    public int getModificadorDestreza() {
        return modDestreza;
    }

    @Override
    public int getModificadorHabilidadMagica() {
        return modHabilidadMagica;
    }
}
