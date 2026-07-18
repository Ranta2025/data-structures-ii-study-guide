/**
 * Ej01: Dijkstra — Camino mínimo desde un origen (⭐⭐)
 *
 * Implementar Dijkstra para grafos ponderados con pesos NO NEGATIVOS.
 * Solo se piden las distancias mínimas a todos los vértices (sin reconstrucción).
 *
 * Diagrama del grafo de prueba:
 *
 *       (0)
 *      /   \
 *     4     1
 *    /       \
 *  (1)───2───(2)───5───(3)
 *    \              /
 *     3            1
 *      \          /
 *       ────(4)────
 *
 * Aristas (dirigidas):
 *   0 → 1 (4), 0 → 2 (1)
 *   1 → 2 (2), 1 → 4 (3)
 *   2 → 3 (5)
 *   3 → 4 (1)
 *   4 → ? (ninguna, es sumidero)
 *
 * Distancias esperadas desde 0:
 *   dist[0] = 0
 *   dist[1] = 4
 *   dist[2] = 1
 *   dist[3] = 6  (0→2→3)
 *   dist[4] = 7  (0→2→3→4)
 *
 * Pistas:
 *   - Usá PriorityQueue<int[]> ordenada por distancia
 *   - NO te olvides de la poda if (d > dist[v]) continue;
 *   - Una Arista tiene: int destino, int peso
 *
 * CASOS BORDE:
 *   - Grafo con un solo vértice
 *   - Vértices inalcanzables desde el origen (dist debe quedar INF)
 *   - Origen igual a destino
 */
public class Ej01_DijkstraBasico {

    static class Arista {
        int destino;
        int peso;

        public Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    /**
     * Devuelve un arreglo con las distancias mínimas desde 'origen'
     * a todos los vértices. Si un vértice es inalcanzable, su distancia
     * queda como Integer.MAX_VALUE.
     */
    public static int[] dijkstra(int origen, java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        // TODO: implementar Dijkstra
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // Grafo de 5 vértices (diagrama arriba)
        int n = 5;
        java.util.List<java.util.List<Arista>> grafo = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new java.util.ArrayList<>());

        grafo.get(0).add(new Arista(1, 4));
        grafo.get(0).add(new Arista(2, 1));
        grafo.get(1).add(new Arista(2, 2));
        grafo.get(1).add(new Arista(4, 3));
        grafo.get(2).add(new Arista(3, 5));
        grafo.get(3).add(new Arista(4, 1));

        int[] dist = dijkstra(0, grafo);

        System.out.println("=== Ej01: Dijkstra Básico ===");
        for (int i = 0; i < n; i++) {
            String d = (dist[i] == Integer.MAX_VALUE) ? "INF" : String.valueOf(dist[i]);
            System.out.println("dist[0→" + i + "] = " + d);
        }

        // Verificación rápida
        boolean ok = dist[0] == 0 && dist[1] == 4 && dist[2] == 1
                && dist[3] == 6 && dist[4] == 7;
        System.out.println(ok ? "✓ OK" : "✗ ERROR");
    }
}
