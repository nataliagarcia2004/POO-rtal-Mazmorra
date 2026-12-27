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

    // Pide la ruta y prueba la lectura de la partida importada.
    private void importarPartida() {
        System.out.print("Ruta del archivo [" + FICHERO_PARTIDA_IMPORTADA + "]: ");
        String ruta = teclado.nextLine().trim();

        if (ruta.isEmpty()) {
            ruta = FICHERO_PARTIDA_IMPORTADA;
        }

        try {
            gestor.probarLectura(ruta);
        } catch (IOException e) {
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
}
