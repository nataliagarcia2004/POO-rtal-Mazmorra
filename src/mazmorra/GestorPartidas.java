/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mazmorra;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author figue
 */
public class GestorPartidas {
    // Tablero leido de la partida importada.
private Casilla[][] tablero;
private Casilla salida;
private List<Personaje> personajes;
private List<Enemigo> enemigos;
private List<Contenedor> contenedores;

public Casilla[][] getTablero() {
    return tablero;
}

public Casilla getSalida() {
    return salida;
}

    // Lee todas las lineas del fichero

    private List<String> leerLineas(String ruta) throws IOException {
        return Files.readAllLines(Path.of(ruta));
    }

    // Separa una linea en campos: OBS por espacios, el resto por tabuladores
    private String[] dividir(String linea) {
        linea = linea.replace("\uFEFF", "").trim();

        String[] partes;
        if (linea.startsWith("OBS")) {
            partes = linea.split("\\s+");
        } else {
            partes = linea.split("\t");
        }

        List<String> campos = new ArrayList<>();
        for (int i = 0; i < partes.length; i++) {
            String campo = partes[i].trim();
            if (!campo.isEmpty()) {
                campos.add(campo);
            }
        }

        return campos.toArray(new String[0]);
    }

    // Convierte un campo a entero, si no es numero, avisa de la linea.
    private int numero(String campo, int nLinea) throws IOException {
        try {
            return Integer.parseInt(campo);
        } catch (NumberFormatException e) {
            throw new IOException("Linea " + nLinea
                    + ": se esperaba un numero y hay '" + campo + "'");
        }
    }

    // Comprueba que la linea tiene el numero de campos esperado.
    private void exigirCampos(String[] c, int esperados, int nLinea)
            throws IOException {
        if (c.length != esperados) {
            throw new IOException("Linea " + nLinea + ": '" + c[0]
                    + "' necesita " + esperados + " campos y tiene " + c.length);
        }
    }

    // Recorre el fichero, valida cada linea y muestra resumen
    public void probarLectura(String ruta) throws IOException {
        List<String> lineas = leerLineas(ruta);

        int obstaculos = 0;
        int contenedores = 0;
        int personajes = 0;
        int enemigos = 0;
        int objetos = 0;

        int i = 0;
        while (i < lineas.size()) {
            int nLinea = i + 1;
            String linea = lineas.get(i);
            i++;

            if (linea.trim().isEmpty()) {
                continue;
            }

            String[] c = dividir(linea);

            if (c[0].equals("OBS")) {
                if ((c.length - 1) % 2 != 0) {
                    throw new IOException("Linea " + nLinea
                            + ": OBS con numero impar de coordenadas");
                }
                for (int k = 1; k < c.length; k++) {
                    numero(c[k], nLinea);
                }
                obstaculos += (c.length - 1) / 2;

            } else if (c[0].equals("EXIT")) {
                exigirCampos(c, 3, nLinea);
                numero(c[1], nLinea);
                numero(c[2], nLinea);

            } else if (c[0].equals("CONT")) {
                exigirCampos(c, 5, nLinea);
                int n = numero(c[1], nLinea);
                numero(c[3], nLinea);
                numero(c[4], nLinea);
                i = saltarObjetos(lineas, i, n);
                objetos += n;
                contenedores++;

            } else if (c[0].equals("PE")) {
                exigirCampos(c, 12, nLinea);
                for (int k = 2; k < 12; k++) {
                    numero(c[k], nLinea);
                }
                int n = numero(c[11], nLinea);
                i = saltarObjetos(lineas, i, n);
                objetos += n;
                personajes++;

            } else if (c[0].equals("ER") || c[0].equals("EM")
                    || c[0].equals("EH") || c[0].equals("ET")) {
                exigirCampos(c, 4, nLinea);
                for (int k = 1; k < 4; k++) {
                    numero(c[k], nLinea);
                }
                enemigos++;

            } else {
                throw new IOException("Linea " + nLinea
                        + ": codigo desconocido '" + c[0] + "'");
            }
        }

        System.out.println("Lectura correcta: " + obstaculos + " obstaculos, "
                + contenedores + " contenedores, " + personajes + " personajes, "
                + enemigos + " enemigos, " + objetos + " objetos.");
    }
    
    // Lee Partida.txt y crea el tablero con sus elementos.
public void leerTablero(String ruta) throws IOException {
    List<String> lineas = leerLineas(ruta);

    tablero = new Casilla[8][8];
    salida = null;
    personajes = new ArrayList<>();
    enemigos = new ArrayList<>();
    contenedores = new ArrayList<>();

    for (int x = 0; x < 8; x++) {
        for (int y = 0; y < 8; y++) {
            tablero[x][y] = new Casilla(x, y, false);
        }
    }

    int i = 0;
    while (i < lineas.size()) {
        int nLinea = i + 1;
        String linea = lineas.get(i);
        i++;

        if (linea.trim().isEmpty()) {
            continue;
        }

        String[] c = dividir(linea);

        if (c[0].equals("OBS")) {
            if ((c.length - 1) % 2 != 0) {
                throw new IOException("Linea " + nLinea
                        + ": OBS con numero impar de coordenadas");
            }

            for (int k = 1; k < c.length; k += 2) {
                int x = numero(c[k], nLinea);
                int y = numero(c[k + 1], nLinea);
                casillaEn(x, y, nLinea);
                tablero[x][y] = new Casilla(x, y, true);
            }

        } else if (c[0].equals("EXIT")) {
            exigirCampos(c, 3, nLinea);
            int x = numero(c[1], nLinea);
            int y = numero(c[2], nLinea);
            salida = casillaEn(x, y, nLinea);

        } else if (c[0].equals("CONT")) {
            exigirCampos(c, 5, nLinea);
            int n = numero(c[1], nLinea);
            int x = numero(c[3], nLinea);
            int y = numero(c[4], nLinea);

            Contenedor contenedor =
                    new Contenedor(c[2], casillaEn(x, y, nLinea));
            contenedores.add(contenedor);

            i = saltarObjetos(lineas, i, n);

        } else if (c[0].equals("PE")) {
            exigirCampos(c, 12, nLinea);

            Personaje personaje = new Personaje(
                    c[1],
                    numero(c[2], nLinea),
                    numero(c[3], nLinea),
                    numero(c[4], nLinea),
                    numero(c[5], nLinea),
                    numero(c[6], nLinea),
                    numero(c[7], nLinea),
                    numero(c[8], nLinea));

            int x = numero(c[9], nLinea);
            int y = numero(c[10], nLinea);
            personaje.setCasilla(casillaEn(x, y, nLinea));
            personajes.add(personaje);

            int n = numero(c[11], nLinea);
            i = saltarObjetos(lineas, i, n);

        } else if (c[0].equals("ER") || c[0].equals("EM")
                || c[0].equals("EH") || c[0].equals("ET")) {

            exigirCampos(c, 4, nLinea);

            TipoEnemigo tipo;
            if (c[0].equals("ER")) {
                tipo = TipoEnemigo.REVENANT;
            } else if (c[0].equals("EM")) {
                tipo = TipoEnemigo.MYRIA;
            } else if (c[0].equals("EH")) {
                tipo = TipoEnemigo.HELLFONT;
            } else {
                tipo = TipoEnemigo.TROLL;
            }

            int salud = numero(c[1], nLinea);
            int x = numero(c[2], nLinea);
            int y = numero(c[3], nLinea);

            Enemigo enemigo =
                    new Enemigo(tipo, salud, casillaEn(x, y, nLinea));
            enemigos.add(enemigo);

        } else {
            throw new IOException("Linea " + nLinea
                    + ": codigo desconocido '" + c[0] + "'");
        }
    }
}

// Devuelve la casilla pedida si las coordenadas estan dentro.
private Casilla casillaEn(int x, int y, int nLinea)
        throws IOException {
    if (x < 0 || x >= 8 || y < 0 || y >= 8) {
        throw new IOException("Linea " + nLinea
                + ": coordenadas fuera del tablero (" + x + "," + y + ")");
    }

    return tablero[x][y];
}

    // Valida las n lineas de objetos que siguen a un CONT o PE.
    private int saltarObjetos(List<String> lineas, int i, int n)
            throws IOException {
        if (n < 0) {
            throw new IOException("Numero de objetos negativo: " + n);
        }

        for (int k = 0; k < n; k++) {
            while (i < lineas.size() && lineas.get(i).trim().isEmpty()) {
                i++;
            }
            if (i >= lineas.size()) {
                throw new IOException("Faltan objetos al final del fichero");
            }
            validarObjeto(dividir(lineas.get(i)), i + 1);
            i++;
        }

        return i;
    }

    // Comprueba el codigo y el numero de campos de una linea de objeto.
    private void validarObjeto(String[] c, int nLinea) throws IOException {
        String codigo = c[0];

        if (codigo.equals("AR")) {
            exigirCampos(c, 3, nLinea);

        } else if (codigo.equals("ARM")) {
            exigirCampos(c, 6, nLinea);

        } else if (codigo.equals("MU")) {
            exigirCampos(c, 4, nLinea);

        } else if (codigo.equals("RE")) {
            exigirCampos(c, 2, nLinea);

        } else if (codigo.equals("AP") || codigo.equals("AD")
                || codigo.equals("AM")) {

            int fijos;
            if (codigo.equals("AM")) {
                fijos = 10;
            } else {
                fijos = 7;
            }

            if (c.length < fijos + 2) {
                throw new IOException("Linea " + nLinea + ": arma incompleta");
            }

            int nCostes = numero(c[fijos - 1], nLinea);
            int posAlcance = fijos + 2 * nCostes;

            if (c.length <= posAlcance + 1) {
                throw new IOException("Linea " + nLinea
                        + ": faltan datos de costes o alcance");
            }

            boolean distancia = c[posAlcance].equals("D");
            if (!distancia && !c[posAlcance].equals("C")) {
                throw new IOException("Linea " + nLinea
                        + ": alcance debe ser C o D");
            }

            int esperados = posAlcance + 2;
            if (distancia) {
                esperados++;
            }
            exigirCampos(c, esperados, nLinea);

        } else {
            throw new IOException("Linea " + nLinea
                    + ": objeto desconocido '" + codigo + "'");
        }
    }

}
