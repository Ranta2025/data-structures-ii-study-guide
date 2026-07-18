/**
 * Ej05: Floyd-Warshall con reconstrucción de caminos (⭐⭐⭐⭐)
 *
 * Extender Floyd-Warshall para que además de las distancias mínimas,
 * permita reconstruir el camino completo entre cualquier par de vértices.
 *
 * Para eso mantené una matriz next[i][j] que guarde el PRIMER vértice
 * intermedio (o el primer paso) en el camino mínimo de i a j.
 *
 * Alternativa más común: guardar el vértice intermedio k en una matriz
 * intermedio[i][j] y reconstruir recursivamente.
 *
 * Diagrama del grafo de prueba:
 *
 *       (0)
 *      /   \
 *     2     6
 *    /       \
 *  (1)───3───(2)
 *    \       /
 *     5     1
 *      \   /
 *       (3)
 *
 * Camino mínimo esperado 0→3: 0→1→2→3 con costo 6
 * (el directo 0→1→3 = 7, 0→2→3 = 7, el mínimo es por 1→2)
 *
 * Pistas:
 *   - Inicializá next[i][j] = j si existe arista directa, -1 si no
 *   - Cuando encontrás un camino mejor (dist[i][k] + dist[k][j] < dist[i][j]),
 *     actualizá next[i][j] = next[i][k]
 *   - Para reconstruir: segui next[i][j] hasta llegar a j
 *
 * CASOS BORDE:
 *   - i == j (camino de un solo vértice)
 *   - No hay camino (devolver lista vacía)
 *   - Múltiples caminos con igual costo
 */
public class Ej05_FloydWarshallCamino {

    static final int INF = Integer.MAX_VALUE / 2;

    /**
     * Ejecuta Floyd-Warshall y devuelve una matriz next[][] para reconstrucción.
     * next[i][j] = el siguiente vértice en el camino mínimo de i a j.
     */
    public static int[][] floydWarshallConCamino(int[][] dist) {
        int n = dist.length;
        // TODO: inicializar next[][] y ejecutar Floyd-Warshall
        return null;
    }

    /**
     * Reconstruye el camino mínimo de i a j usando la matriz next.
     * Devuelve lista vacía si no hay camino.
     */
    public static java.util.List<Integer> reconstruirCamino(int i, int j, int[][] next) {
        // TODO: reconstruir camino
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        int n = 4;
        int[][] dist = {
            {0, 2, 6, INF},
            {INF, 0, 3, 5},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };

        int[][] next = floydWarshallConCamino(dist);

        System.out.println("=== Ej05: Floyd-Warshall con Camino ===");

        // Mostrar distancias
        System.out.println("Matriz de distancias:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String d = (dist[i][j] == INF) ? "INF" : String.valueOf(dist[i][j]);
                System.out.printf("%4s ", d);
            }
            System.out.println();
        }

        // Mostrar caminos
        System.out.println("\nCaminos:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    java.util.List<Integer> camino = reconstruirCamino(i, j, next);
                    System.out.println(i + " → " + j + ": " + camino
                            + " (costo=" + (dist[i][j] == INF ? "INF" : dist[i][j]) + ")");
                }
            }
        }

        // Verificación
        boolean ok = dist[0][3] == 6 && dist[1][3] == 4 && dist[0][2] == 5;
        System.out.println(ok ? "✓ OK" : "✗ ERROR");
    }
}
