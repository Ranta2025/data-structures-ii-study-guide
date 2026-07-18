/**
 * Ej10: Camino más corto en grafo NO ponderado con BFS (⭐⭐⭐)
 *
 * IMPORTANTE: Si el grafo no tiene pesos, NO necesitás Dijkstra.
 * BFS con un arreglo de padres ya encuentra el camino más corto en O(V+E),
 * que es mucho más rápido que O((V+E) log V).
 *
 * Implementar BFS que devuelva el camino más corto entre dos vértices
 * en un grafo NO ponderado (o donde todas las aristas pesan 1).
 *
 * Diagrama del grafo de prueba:
 *
 *    (0)───(1)───(2)───(3)
 *     |     |           |
 *     |     |           |
 *    (4)───(5)         (6)
 *
 * Aristas (no dirigidas):
 *   0-1, 0-4
 *   1-2, 1-5
 *   2-3
 *   3-6
 *   4-5
 *
 * Camino más corto de 0 a 6: 0→1→2→3→6 (4 aristas)
 *
 * Pistas:
 *   - Usá una cola (Queue / LinkedList)
 *   - Mantené boolean[] visitado para no repetir vértices
 *   - Mantené int[] padre para reconstruir el camino
 *   - Cuando llegués al destino, parás (no hace falta seguir)
 *
 * CASOS BORDE:
 *   - Origen == destino (camino de un paso)
 *   - Destino inalcanzable (lista vacía)
 *   - Grafo vacío (0 vértices)
 *   - Grafo con un solo vértice
 */
public class Ej10_CaminoNoPonderado {

    /**
     * Encuentra el camino más corto entre origen y destino en un grafo NO ponderado.
     * @param grafo lista de adyacencia
     * @param origen vértice de inicio
     * @param destino vértice destino
     * @return lista de vértices en orden (origen → ... → destino), o lista vacía
     *         si no hay camino
     */
    public static java.util.List<Integer> bfsCamino(
            java.util.List<java.util.List<Integer>> grafo,
            int origen, int destino) {
        // TODO: implementar BFS con padres
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        int n = 7;
        java.util.List<java.util.List<Integer>> grafo = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new java.util.ArrayList<>());

        // Aristas no dirigidas
        int[][] aristas = {
            {0, 1}, {0, 4},
            {1, 2}, {1, 5},
            {2, 3},
            {3, 6},
            {4, 5}
        };
        for (int[] a : aristas) {
            grafo.get(a[0]).add(a[1]);
            grafo.get(a[1]).add(a[0]);
        }

        System.out.println("=== Ej10: BFS para camino mínimo (no ponderado) ===");

        java.util.List<Integer> camino = bfsCamino(grafo, 0, 6);
        System.out.println("Camino de 0 a 6: " + camino);

        boolean ok = camino.equals(java.util.Arrays.asList(0, 1, 2, 3, 6));
        System.out.println(ok ? "✓ OK" : "✗ ERROR");

        // Probar origen == destino
        java.util.List<Integer> mismo = bfsCamino(grafo, 3, 3);
        System.out.println("Camino de 3 a 3: " + mismo);
        boolean ok2 = mismo.equals(java.util.Arrays.asList(3));
        System.out.println(ok2 ? "✓ OK" : "✗ ERROR");

        // Probar destino inalcanzable
        System.out.println("Camino de 0 a 99: " + bfsCamino(grafo, 0, 99));
    }
}
