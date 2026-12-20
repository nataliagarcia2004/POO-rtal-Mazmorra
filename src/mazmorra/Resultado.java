/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mazmorra;

import java.io.Serializable;

/**
 *
 * @author Natalia Garcia
 */
public record Resultado(
        EstadoResultado estado,
        int numeroImpactos,
        int numeroPifias
) implements Serializable {
}
