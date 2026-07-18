/**
 * Ej10 - Problema de conectividad de ciudades
 *
 * Dificultad: ⭐⭐⭐⭐
 *
 * Dado un conjunto de N ciudades y M conexiones posibles con sus costos,
 * encontrar la forma mas barata de conectarlas todas (aplicacion directa de MST).
 *
 * Entrada: matriz de adyacencia NxN donde costo[i][j] es el costo de
 * conectar la ciudad i con la j (0 si no hay conexion posible o i==j).
 *
 * Salida: el costo total minimo para conectar todas las ciudades.
 * Si no es posible conectarlas todas, devolver -1.
 *
 * Metodo: usar Prim (grafo denso) o Kruskal (si pasan aristas).
 * La firma es int conectarCiudades(int[][] costos).
 */
import java.util.*;

public class Ej10_ConectividadCiudades {

    // TODO: implementar conectarCiudades
    public static int conectarCiudades(int[][] costos) {
        int n = costos.length;
        return -1; // placeholder
    }

    public static void main(String[] args) {
        // Ejemplo tipico: 5 ciudades con conexiones
        // Matriz simetrica, 0 = sin conexion directa
        int[][] costos = {
            {0, 10, 5, 0, 0},
            {10, 0, 8, 3, 0},
            {5, 8, 0, 4, 12},
            {0, 3, 4, 0, 6},
            {0, 0, 12, 6, 0}
        };
        // MST: (B-D)=3 + (C-D)=4 + (A-C)=5 + (D-E)=6 = 18
        int total = conectarCiudades(costos);
        assert total == 18 : "Costo minimo debe ser 18, pero dio " + total;
        System.out.println("Costo total (5 ciudades): $" + total);

        // Test: red incompleta (disconexa)
        int[][] incompleta = {
            {0, 5, 0},
            {5, 0, 0},
            {0, 0, 0}  // ciudad 3 aislada
        };
        int total2 = conectarCiudades(incompleta);
        assert total2 == -1 : "Red incompleta debe devolver -1, pero dio " + total2;
        System.out.println("Red incompleta: " + total2 + " (correcto)");

        // Test: 2 ciudades, 1 conexion
        int[][] dos = {
            {0, 7},
            {7, 0}
        };
        int total3 = conectarCiudades(dos);
        assert total3 == 7 : "2 ciudades deben costar 7, pero dio " + total3;
        System.out.println("2 ciudades: $" + total3);

        // Test: 3 ciudades triangulo
        int[][] triangulo = {
            {0, 10, 20},
            {10, 0, 5},
            {20, 5, 0}
        };
        int total4 = conectarCiudades(triangulo);
        assert total4 == 15 : "Triangulo debe costar 10+5=15, pero dio " + total4;
        System.out.println("Triangulo: $" + total4);

        // Test: caso realista (6 ciudades, varias conexiones)
        int[][] red = {
            {0, 0, 7, 0, 0, 3},
            {0, 0, 0, 5, 0, 2},
            {7, 0, 0, 0, 4, 0},
            {0, 5, 0, 0, 6, 1},
            {0, 0, 4, 6, 0, 0},
            {3, 2, 0, 1, 0, 0}
        };
        int total5 = conectarCiudades(red);
        System.out.println("Red 6 ciudades: $" + total5);

        System.out.println("✓ Ej10: Conectividad de ciudades OK");
    }
}
