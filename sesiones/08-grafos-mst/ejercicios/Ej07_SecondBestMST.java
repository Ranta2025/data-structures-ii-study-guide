/**
 * Ej07 — Second-Best MST
 *
 * Dificultad: ⭐⭐⭐⭐⭐
 *
 * Dado un grafo conexo con pesos, encontrá el segundo MST con el menor peso
 * posible (estrictamente mayor que el MST, o igual si hay múltiples MSTs).
 *
 * Estrategia (versión simple):
 *   1. Encontrar el MST con Kruskal (guardar las aristas)
 *   2. Para cada arista e del MST:
 *      a. Prohibir e (no usarla)
 *      b. Ejecutar Kruskal de nuevo sin e
 *      c. Si el resultado es conexo (tiene V-1 aristas), guardar el peso
 *   3. El second-best MST es el mínimo peso entre todos los candidatos
 *      que sea >= peso del MST (si es igual, hay múltiples MSTs)
 *
 * Si solo hay un MST, devolver el segundo mejor (estrictamente mayor).
 * Si no hay second-best (ej: grafo muy chico), devolver -1.
 */
import java.util.*;

public class Ej07_SecondBestMST {

    static class Arista {
        int origen, destino, peso;
        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }

    // Reusar Union-Find
    static class UnionFind {
        int[] padre, rango;
        UnionFind(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }
        int find(int x) {
            if (padre[x] != x) padre[x] = find(padre[x]);
            return padre[x];
        }
        void union(int a, int b) {
            int raizA = find(a), raizB = find(b);
            if (raizA == raizB) return;
            if (rango[raizA] < rango[raizB]) padre[raizA] = raizB;
            else if (rango[raizA] > rango[raizB]) padre[raizB] = raizA;
            else { padre[raizB] = raizA; rango[raizA]++; }
        }
    }

    // TODO: implementar secondBestMST
    public static int secondBestMST(List<Arista> aristas, int V) {
        return -1; // placeholder
    }

    public static void main(String[] args) {
        // Grafo de prueba con UN solo MST
        // Aristas: (0-1)=1, (0-2)=2, (1-2)=3
        // MST = {1, 2} peso=3, second-best = {1, 3} peso=4
        List<Arista> aristas1 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1),
            new Arista(0, 2, 2),
            new Arista(1, 2, 3)
        ));
        int sb1 = secondBestMST(aristas1, 3);
        assert sb1 == 4 : "Second-best debe ser 4, pero dio " + sb1;
        System.out.println("Second-best (triángulo único): " + sb1);

        // Grafo con MÚLTIPLES MSTs (pesos repetidos)
        // Aristas: (0-1)=1, (0-2)=1, (1-2)=1
        // Todos los pares forman MST de peso=2, second-best también es 2
        List<Arista> aristas2 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1),
            new Arista(0, 2, 1),
            new Arista(1, 2, 1)
        ));
        int sb2 = secondBestMST(aristas2, 3);
        assert sb2 == 2 : "Second-best debe ser 2 (pesos iguales), pero dio " + sb2;
        System.out.println("Second-best (múltiples MSTs): " + sb2);

        // Grafo más grande (ejemplo del README)
        List<Arista> aristas3 = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 1), new Arista(0, 2, 2),
            new Arista(1, 3, 2), new Arista(2, 3, 3),
            new Arista(2, 4, 1), new Arista(3, 4, 3)
        ));
        int sb3 = secondBestMST(aristas3, 5);
        System.out.println("Second-best (grafo 5 vértices): " + sb3);
        // MST=6, second-best debería ser 7 (reemplazar (0-1)=1 con (1-3)=2? o similar)
        assert sb3 == 7 || sb3 == 6 : "Second-best debe ser 6 o 7, pero dio " + sb3;

        System.out.println("✓ Ej07: Second-Best MST OK");
    }
}
