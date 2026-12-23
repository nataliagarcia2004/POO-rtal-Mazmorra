/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mazmorra;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author figue
 */
public class Ranking {

    private List<RegistroRanking> registros;

    public Ranking() {
        registros = new ArrayList<>();
    }

    public void registrarPartida(String nombre, int puntos) {
        RegistroRanking nuevo = new RegistroRanking(nombre, puntos);

        int posicion = 0;
        while (posicion < registros.size()
                && registros.get(posicion).puntos() >= nuevo.puntos()) {
            posicion++;
        }

        registros.add(posicion, nuevo);
    }

    public List<RegistroRanking> obtenerRanking() {
        List<RegistroRanking> copia = new ArrayList<>();

        for (int i = 0; i < registros.size(); i++) {
            copia.add(registros.get(i));
        }

        return copia;
    }

    public void guardarRanking(String rutaArchivo) {
        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(rutaArchivo))) {

            salida.writeObject(registros);

        } catch (IOException e) {
            System.out.println("No se pudo guardar el ranking: " + e.getMessage());
        }
    }

    public void cargarRanking(String rutaArchivo) {
        if (!Files.exists(Path.of(rutaArchivo))) {
            return;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(rutaArchivo))) {

            List<RegistroRanking> cargados
                    = (List<RegistroRanking>) entrada.readObject();

            if (cargados == null) {
                return;
            }

            registros.clear();
            for (int i = 0; i < cargados.size(); i++) {
                RegistroRanking r = cargados.get(i);
                registrarPartida(r.nombre(), r.puntos());
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No se pudo cargar el ranking: " + e.getMessage());
        }
    }

}
