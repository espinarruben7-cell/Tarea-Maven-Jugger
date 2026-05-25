package com.u_tad.dawe.app;

import java.util.Random;

import com.u_tad.dawe.model.JugadorJugger;

public class EquipoJugger {

    public static void main(String[] args) {
        // Misión 7: Crear dos guerreros usando el constructor 
        JugadorJugger g1 = new JugadorJugger("Odin", 10);
        JugadorJugger g2 = new JugadorJugger("Freya", 4);

        // Objeto Random para simular los eventos aleatorios de la batalla
        Random dados = new Random();

        System.out.println("=== COMIENZAN LAS 10 JORNADAS DE LA ARENA ==="); 

        // Bucle para simular las 10 jornadas 
        for (int jornada = 1; jornada <= 10; jornada++) {
            
            // En cada jornada sumamos estadísticas acumulativas de forma aleatoria 
            g1.setKilosGolpeados(g1.getKilosGolpeados() + dados.nextInt(8)); // Suma entre 0 y 7 
            g1.setParadas(g1.getParadas() + dados.nextInt(4));               // Suma entre 0 y 3 
            g1.setTiempoEnCampo(g1.getTiempoEnCampo() + dados.nextInt(45));  // Minutos en campo

            g2.setKilosGolpeados(g2.getKilosGolpeados() + dados.nextInt(8)); 
            g2.setParadas(g2.getParadas() + dados.nextInt(4));               
            g2.setTiempoEnCampo(g2.getTiempoEnCampo() + dados.nextInt(45));  

            // El Consejo exige mostrar estadísticas únicamente en la jornada 5 y 10 
            if (jornada == 5 || jornada == 10) {
                System.out.println("\n-------------------------------------------");
                System.out.println(" REPORTE OFICIAL: JORNADA " + jornada); 
                System.out.println("-------------------------------------------");
                imprimirFicha(g1); 
                imprimirFicha(g2); 
            }
        }
    }

    // Método para ordenar la salida en consola de forma limpia 
    public static void imprimirFicha(JugadorJugger guerrero) {
        System.out.println("Guerrero: " + guerrero.getNombre() + " | Dorsal: #" + guerrero.getDorsal());
        System.out.println(" * Kilos Golpeados: " + guerrero.getKilosGolpeados() + " kg"); 
        System.out.println(" * Paradas con éxito: " + guerrero.getParadas());             
        System.out.println(" * Tiempo acumulado en campo: " + guerrero.getTiempoEnCampo() + " min."); 
        System.out.println();
    }
}