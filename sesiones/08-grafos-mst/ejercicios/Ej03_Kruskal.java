/**
 * Ej03 — Kruskal básico
 *
 * Dificultad: ⭐⭐⭐
 *
 * Implementá el algoritmo de Kruskal para encontrar el MST de un grafo.
 *
 * Requisitos:
 *   1. Implementar la clase Arista con Comparable<Arista> por peso
 *   2. Implementar Union-Find (podés reusar tu implementación optimizada)
 *   3. Implementar kruskal(List<Arista>, int V) que devuelva el MST
 *
 * El método debe devolver el peso TOTAL del MST (int).
 * Si el grafo es disconexo, devolver -1.
 */
import java.util.*;

public class Ej03_Kruskal {

    // TODO: implementar clase Arista con Comparable
    static class Arista {
        int origen, destino, peso;

        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }

    // TODO: implementar Union-Find optimizado (o copiar de Ej02)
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

    // TODO: implementar kruskal
    public static int kruskal(List<Arista> aristas, int V) {
        return -1; // placeholder
    }

    public static void main(String[] args) {
        // Grafo de prueba: mismo del README
        // A(0) --1-- B(1)        Aristas: (C-E)=1, (A-B)=1, (A-C)=2,
        // |          |                    (B-D)=2, (C-D)=3, (D-E)=3
        // 2          2
        // |          |          MST esperado: (C-E)=1 + (A-B)=1 + (A-C)=2 + (B-D)=2 = 6
        // C(2) --3-- D(2)
        // |          |
        // 1          3
        // |          |
        // E(4) ------+
        List<Arista> aristas = new ArrayList<>();
        aristas.add(new Arista(0, 1, 1));
        aristas.add(new Arista(0, 2, 2));
        aristas.add(new Arista(1, 3, 2));
        aristas.add(new Arista(2, 3, 3));
        aristas.add(new Arista(2, 4, 1));
        aristas.add(new Arista(3, 4, 3));

        int peso = kruskal(aristas, 5);
        assert peso == 6 : "MST debe pesar 6, pero dio " + peso;
        System.out.println("MST peso: " + peso);

        // Test: grafo completo simple (triángulo)
        List<Arista> triangulo = new ArrayList<>();
        triangulo.add(new Arista(0, 1, 5));
        triangulo.add(new Arista(1, 2, 3));
        triangulo.add(new Arista(0, 2, 1));

        peso = kruskal(triangulo, 3);
        assert peso == 4 : "MST debe pesar 1+3=4, pero dio " + peso;
        System.out.println("Triángulo MST peso: " + peso);

        // Test: grafo disconexo
        List<Arista> disconexo = new ArrayList<>();
        disconexo.add(new Arista(0, 1, 1));
        disconexo.add(new Arista(2, 3, 2));
        peso = kruskal(disconexo, 4);
        assert peso == -1 : "Grafo disconexo debe devolver -1, pero dio " + peso;
        System.out.println("Disconexo: " + peso + " (correcto)");

        System.out.println("✓ Ej03: Kruskal OK");
    }
}
