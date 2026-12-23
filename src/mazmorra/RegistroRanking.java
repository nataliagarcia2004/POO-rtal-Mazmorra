/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mazmorra;
import java.io.Serializable;

/**
 *
 * @author figue
 */

// Entrada inmutable del ranking: nombre del jugador/equipo y puntuación
public record RegistroRanking(String nombre, int puntos) implements Serializable { }
