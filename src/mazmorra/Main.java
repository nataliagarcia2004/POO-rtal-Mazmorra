/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mazmorra;

import java.util.List;
import java.util.Scanner;
import java.io.IOException;

/**
 *
 * @author figue
 */
public class Main {

    private static final String FICHERO_RANKING = "ranking.ser";
    private static final String FICHERO_PARTIDA_GUARDADA = "partida_guardada.dat";
    private static final String FICHERO_PARTIDA_IMPORTADA = "Partida.txt";

    private Scanner teclado;
    private Ranking ranking;
    private GestorPartidas gestor;

    public Main() {
        teclado = new Scanner(System.in);
        ranking = new Ranking();
        gestor = new GestorPartidas();
        ranking.cargarRanking(FICHERO_RANKING);
    }

    public static void main(String[] args) {
        Main programa = new Main();
        programa.ejecutar();
    }

    // Menu en bucle hasta salir. Opcion como texto, una letra no rompe.
    public void ejecutar() {
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            String opcion = teclado.nextLine().trim();

            if (opcion.equals("1")) {
                System.out.println("Nueva partida: todavia no esta hecha.");
            } else if (opcion.equals("2")) {
                importarPartida();
            } else if (opcion.equals("3")) {
                cargarPartida();
            } else if (opcion.equals("4")) {
                mostrarRanking();
            } else if (opcion.equals("5")) {
                salir = true;
            } else {
                System.out.println("Opcion no valida. Elige un numero del 1 al 5.");
            }
        }
    }

  // Pide la ruta, lee el tablero y lo muestra.
private void importarPartida() {
    System.out.print("Ruta del archivo [" + FICHERO_PARTIDA_IMPORTADA + "]: ");
    String ruta = teclado.nextLine().trim();

    if (ruta.isEmpty()) {
        ruta = FICHERO_PARTIDA_IMPORTADA;
    }

    try {
        gestor.leerTablero(ruta);
        mostrarTablero(gestor.getTablero(), gestor.getSalida());
    } catch (IOException | IllegalArgumentException e) {
        System.out.println("Error al importar: " + e.getMessage());
    }
}

    // Cargar partida: todavia depende de Juego.
    private void cargarPartida() {
        System.out.println("Cargar partida: todavia no esta hecha.");
    }

    // Solo imprime el menu.
    private void mostrarMenu() {
        System.out.println();
        System.out.println("=== PORTAL A LA MAZMORRA ===");
        System.out.println("1. Nueva partida");
        System.out.println("2. Importar partida");
        System.out.println("3. Cargar partida guardada");
        System.out.println("4. Ver ranking");
        System.out.println("5. Salir");
        System.out.print("Elige una opcion: ");
    }

    // Pide la copia ordenada a Ranking y la pinta con posicion.
    private void mostrarRanking() {
        List<RegistroRanking> registros = ranking.obtenerRanking();

        System.out.println();
        System.out.println("=== RANKING ===");

        if (registros.isEmpty()) {
            System.out.println("Todavia no hay puntuaciones.");
        } else {
            for (int i = 0; i < registros.size(); i++) {
                RegistroRanking registro = registros.get(i);
                System.out.println((i + 1) + ". " + registro.nombre()
                        + " - " + registro.puntos() + " puntos");
            }
        }

    }

    // ---------- Mostrar información 
// Mostrar  los datos y el inventario de un personaje.
    private void mostrarPersonaje(Personaje p) {
        System.out.println("====PERSONAJE ===");
        System.out.println("Nombre: " + p.getNombre());
        System.out.println("Salud: " + p.getSalud()
                + "/" + p.getSaludMax());
        System.out.println("Energia: " + p.getEnergia()
                + "/" + p.getEnergiaMax());
        System.out.println("Mana: " + p.getMana()
                + "/" + p.getManaMax());
        System.out.println("Acciones restantes: "
                + p.getAccionesRestantes());

        System.out.println("Fuerza: " + p.getFuerza());
        System.out.println("Destreza: " + p.getDestreza());
        System.out.println("Habilidad magica: "
                + p.getHabilidadMagica());
        System.out.println("Proteccion: " + p.getProteccion());

        Arma manoDerecha = p.getManoDerecha();
        if (manoDerecha == null) {
            System.out.println("Mano derecha: -");
        } else {
            System.out.println("Mano derecha: " + manoDerecha.getNombre());
        }

        Arma manoIzquierda = p.getManoIzquierda();
        if (manoIzquierda == null) {
            System.out.println("Mano izquierda: -");
        } else {
            System.out.println("Mano izquierda: " + manoIzquierda.getNombre());
        }

        Armadura armadura = p.getArmadura();
        if (armadura == null) {
            System.out.println("Armadura: -");
        } else {
            System.out.println("Armadura: " + armadura.getNombre());
        }

        if (p.tieneReliquia()) {
            System.out.println("Reliquia: si");
        } else {
            System.out.println("Reliquia: no");
        }

        System.out.println("Valor del inventario: "
                + p.calcularPuntuacion() + " oro");

        System.out.println("Inventario:");
        List<Objeto> inventario = p.getInventario();

        if (inventario.isEmpty()) {
            System.out.println("  (vacio)");
        } else {
            for (Objeto objeto : inventario) {
                System.out.println("  - " + objeto.getNombre());
            }
        }
    }


    
    
    
    
    
   //----------- TABLERO 
    // Imprime el tablero 8x8: x es la columna e y es la fila
private void mostrarTablero(Casilla[][] tablero, Casilla salida) {
    System.out.println();
    System.out.println("=== TABLERO ===");
    System.out.println("  0 1 2 3 4 5 6 7");

    for (int y = 0; y < 8; y++) {
        System.out.print(y + " ");

        for (int x = 0; x < 8; x++) {
            Casilla casilla = tablero[x][y];
            char simbolo;

            if (casilla.getOcupante() instanceof Personaje) {
                simbolo = 'P';
            } else if (casilla.getOcupante() instanceof Enemigo) {
                simbolo = 'E';
            } else if (casilla.getContenedor() != null) {
                simbolo = 'C';
            } else if (salida != null
                    && salida.getX() == x
                    && salida.getY() == y) {
                simbolo = 'S';
            } else if (!casilla.esTransitable()) {
                simbolo = '#';
            } else {
                simbolo = '.';
            }

            System.out.print(simbolo + " ");
        }

        System.out.println();
    }
System.out.println();
    System.out.println("P personaje | E enemigo | C contenedor");
    System.out.println("S salida | # obstaculo | . vacio");
}
     
}
