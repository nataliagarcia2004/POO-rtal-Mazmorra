package mazmorra;

public class prueba1 {

    public static void main(String[] args) {

        Personaje p = new Personaje(
                "Callan", 10, 10, 2, 1, 1, 5, 5);

        ArmaduraMagica am = new ArmaduraMagica(
                "Cota Arcana", 2, 1, 0, 1);

        p.agregarObjeto(am);

        System.out.println("--- ATRIBUTOS INICIALES ---");
        System.out.println("Fuerza: " + p.getFuerza());
        System.out.println("Destreza: " + p.getDestreza());
        System.out.println("Magia: " + p.getHabilidadMagica());

        p.equipar(am);

        System.out.println("\n--- ARMADURA MAGICA EQUIPADA ---");
        System.out.println("Fuerza: " + p.getFuerza());
        System.out.println("Destreza: " + p.getDestreza());
        System.out.println("Magia: " + p.getHabilidadMagica());
        System.out.println("Proteccion: " + p.getProteccion());

        p.desequipar(am);

        System.out.println("\n--- ARMADURA DESEQUIPADA ---");
        System.out.println("Fuerza: " + p.getFuerza());
        System.out.println("Destreza: " + p.getDestreza());
        System.out.println("Magia: " + p.getHabilidadMagica());
        System.out.println("Proteccion: " + p.getProteccion());
    }
}