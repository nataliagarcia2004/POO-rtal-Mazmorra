/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

/**
 *
 * @author Natalia Garcia
 */
public class prueba1 {

    public static void main(String[] args) {

        // PRUEBA 1: Reliquia
        Reliquia r = new Reliquia("Reliquia Ancestral");

        System.out.println("--- RELIQUIA ---");
        System.out.println("Nombre: " + r.getNombre());
        System.out.println("Valor: " + r.getValorOro());


        // PRUEBA 2: Armadura
        Armadura a = new Armadura("Coraza", 2);

        System.out.println("\n--- ARMADURA ---");
        System.out.println("Nombre: " + a.getNombre());
        System.out.println("Proteccion: " + a.getPoderProteccion());
        System.out.println("Valor: " + a.getValorOro());


        // PRUEBA 3: Armadura magica
        ArmaduraMagica am =
                new ArmaduraMagica("Cota Arcana", 2, 1, 0, 1);

        System.out.println("\n--- ARMADURA MAGICA ---");
        System.out.println("Nombre: " + am.getNombre());
        System.out.println("Proteccion: " + am.getPoderProteccion());
        System.out.println("Valor: " + am.getValorOro());
        System.out.println("Mod. fuerza: " + am.getModificadorFuerza());
        System.out.println("Mod. destreza: " + am.getModificadorDestreza());
        System.out.println("Mod. magia: " + am.getModificadorHabilidadMagica());


        // PRUEBA 4: Municion
        Municion m =
                new Municion("Flechas", TipoMunicion.FLECHAS, 2);

        System.out.println("\n--- MUNICION ---");
        System.out.println("Nombre: " + m.getNombre());
        System.out.println("Tipo: " + m.getTipo());
        System.out.println("Cantidad inicial: " + m.getCantidad());
        System.out.println("Valor inicial: " + m.getValorOro());

        System.out.println("Consumir: " + m.consumirUnidad());
        System.out.println("Cantidad: " + m.getCantidad());

        System.out.println("Consumir: " + m.consumirUnidad());
        System.out.println("Cantidad: " + m.getCantidad());

        System.out.println("Consumir: " + m.consumirUnidad());
        System.out.println("Cantidad final: " + m.getCantidad());
        System.out.println("Valor final: " + m.getValorOro());


        // PRUEBA 5: Polimorfismo
        System.out.println("\n--- POLIMORFISMO ---");

        Objeto[] objetos = {r, a, am, m};

        for (Objeto o : objetos) {
            System.out.println(o.getNombre() + ": " + o.getValorOro());
        }


        // PRUEBA 6: Cantidad negativa
        System.out.println("\n--- CONTROL DE ERRORES ---");

        try {
            Municion incorrecta =
                    new Municion("Piedras", TipoMunicion.PIEDRAS, -1);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}