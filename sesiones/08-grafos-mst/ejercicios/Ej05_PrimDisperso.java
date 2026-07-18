/**
 * Ej05 — Prim para grafo DISPERSO (con lista de adyacencia + PriorityQueue)
 *
 * Dificultad: ⭐⭐⭐⭐
 *
 * Implementá Prim para un grafo disperso usando listas de adyacencia
 * y una PriorityQueue (min-heap).
 *
 * Complejidad esperada: O((V+E) log V)
 *
 * El grafo se representa como List<List<Arista>> donde cada lista contiene
 * las aristas que salen de ese vértice.
 *
 * Arista tiene: int destino, int peso
 *
 * Implementar:
 *   int primMST(List<List<Arista>> grafo, int inicio):
 *     - Devuelve el peso total del MST
 *     - Usa PriorityQueue<Arista> ordenada por peso
 *     - Usa boolean[] enMST para marcar vértices ya incluidos
 */
import java.util.*;

public class Ej05_PrimDisperso {

    static class Arista {
        int destino, peso;
        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    // TODO: implementar Prim con lista de adyacencia + PriorityQueue
    public static int primMST(List<List<Arista>> grafo, int inicio) {
        int n = grafo.size();
        // ...
        return -1; // placeholder
    }

    public static void main(String[] args) {
        // Grafo disperso de prueba
        // 0 ---1--- 1
        // |         |
        // 2         3
        // |         |
        // 2 ---4--- 3
        //         |
        //         5
        //         |
        //         4
        int V = 6;
        List<List<Arista>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());

        // Aristas no dirigidas
        grafo.get(0).add(new Arista(1, 1));
        grafo.get(1).add(new Arista(0, 1));

        grafo.get(0).add(new Arista(2, 2));
        grafo.get(2).add(new Arista(0, 2));

        grafo.get(1).add(new Arista(3, 3));
        grafo.get(3).add(new Arista(1, 3));

        grafo.get(2).add(new Arista(3, 4));
        grafo.get(3).add(new Arista(2, 4));

        grafo.get(2).add(new Arista(4, 5));
        grafo.get(4).add(new Arista(2, 5));

        grafo.get(4).add(new Arista(5, 6));
        grafo.get(5).add(new Arista(4, 6));

        // MST esperado: (0-1)=1 + (0-2)=2 + (1-3)=3 + (2-4)=5 + (4-5)=6 = 17
        int peso = primMST(grafo, 0);
        assert peso == 17 : "MST debe pesar 17, pero dio " + peso;
        System.out.println("MST peso (inicio=0): " + peso);

        // Mismo peso desde otro inicio
        int peso2 = primMST(grafo, 4);
        assert peso2 == 17 : "MST no depende del inicio, pero dio " + peso2;
        System.out.println("MST peso (inicio=4): " + peso2);

        // Grafo mínimo: 2 vértices
        List<List<Arista>> g2 = new ArrayList<>();
        g2.add(new ArrayList<>());
        g2.add(new ArrayList<>());
        g2.get(0).add(new Arista(1, 10));
        g2.get(1).add(new Arista(0, 10));

        int peso3 = primMST(g2, 0);
        assert peso3 == 10 : "MST de 2 vértices debe pesar 10, pero dio " + peso3;
        System.out.println("2 vértices: " + peso3);

        System.out.println("✓ Ej05: Prim disperso OK");
    }
}
