/**
 * Ej04 — Prim para grafo DENSO (con matriz de adyacencia)
 *
 * Dificultad: ⭐⭐⭐⭐
 *
 * Implementá Prim para un grafo denso usando una matriz de adyacencia y
 * un arreglo para trackear el peso mínimo (SIN PriorityQueue).
 *
 * Complejidad esperada: O(V²)
 *
 * El grafo se representa con int[V][V] donde grafo[i][j] = peso de la arista
 * (0 si no hay arista). Es no dirigido y conexo.
 *
 * Implementar:
 *   int primMST(int[][] grafo, int inicio):
 *     - Devuelve el peso total del MST
 *     - Usa arreglo pesoMinimo[] y boolean enMST[]
 *     - En cada iteración, busca el vértice NO incluído con menor pesoMinimo
 *     - Actualiza pesoMinimo de los vecinos
 */
import java.util.*;

public class Ej04_PrimDenso {

    // TODO: implementar Prim con matriz de adyacencia (O(V²))
    public static int primMST(int[][] grafo, int inicio) {
        int n = grafo.length;
        // ...
        return -1; // placeholder
    }

    public static void main(String[] args) {
        // Grafo denso de prueba (V=6, varios pesos)
        int INF = Integer.MAX_VALUE;
        int[][] grafo = {
            {0, 4, 0, 0, 0, 2},
            {4, 0, 6, 0, 0, 3},
            {0, 6, 0, 5, 0, 1},
            {0, 0, 5, 0, 7, 8},
            {0, 0, 0, 7, 0, 9},
            {2, 3, 1, 8, 9, 0}
        };

        int peso = primMST(grafo, 0);
        // MST esperado: (0-5)=2 + (5-2)=1 + (5-1)=3 + (2-3)=5 + (3-4)=7 = 18
        assert peso == 18 : "MST debe pesar 18, pero dio " + peso;
        System.out.println("MST peso (inicio=0): " + peso);

        // Probar con otro vértice inicial (debe dar el mismo peso)
        int peso2 = primMST(grafo, 3);
        assert peso2 == 18 : "El MST no depende del inicio, pero dio " + peso2;
        System.out.println("MST peso (inicio=3): " + peso2);

        // Grafo más chico: triángulo
        int[][] triangulo = {
            {0, 5, 1},
            {5, 0, 3},
            {1, 3, 0}
        };
        int peso3 = primMST(triangulo, 0);
        assert peso3 == 4 : "MST triángulo debe pesar 4, pero dio " + peso3;
        System.out.println("Triángulo: " + peso3);

        System.out.println("✓ Ej04: Prim denso OK");
    }
}
