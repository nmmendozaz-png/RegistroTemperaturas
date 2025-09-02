/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class RegistroTemperaturas {
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 2;

        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

        for (int c = 0; c < ciudades.length; c++) {
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < semanas; s++) {
                    temperaturas[c][d][s] = 20 + Math.random() * 10;
                }
            }
        }

        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d - Promedio: %.2f °C%n", s + 1, promedio);
            }
            System.out.println();
        }
    }
}

/**
 *
 * @author USER
 */

