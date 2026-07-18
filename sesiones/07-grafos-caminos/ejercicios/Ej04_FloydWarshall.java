/**
 * Ej04: Floyd-Warshall — Distancias mínimas (⭐⭐⭐)
 *
 * Implementar Floyd-Warshall para encontrar la distancia mínima entre
 * TODOS los pares de vértices de un grafo dirigido ponderado.
 *
 * El grafo se recibe como una matriz de adyacencia int[n][n] donde:
 *   - dist[i][j] = peso de la arista i→j si existe
 *   - dist[i][j] = INF si NO hay arista directa
 *   - dist[i][i] = 0
 *
 * Diagrama del grafo de prueba:
 *
 *       (0)
 *      /   \
 *     3     8
 *    /       \
 *  (1)───1───(2)
 *    \       /
 *     4     2
 *      \   /
 *       (3)
 *
 * Matriz de entrada:
 *   [ [0, 3, 8, INF],
 *     [INF, 0, 1, 4],
 *     [INF, INF, 0, 2],
 *     [INF, INF, INF, 0] ]
 *
 * Después de Floyd-Warshall, dist[0][3] debería ser 6 (0→1→2→3 = 3+1+2)
 *
 * Pistas:
 *   - Usá Integer.MAX_VALUE / 2 como INF para evitar overflow al sumar
 *   - Tres bucles anidados: k (intermedio), i (origen), j (destino)
 *   - Solo actualizá si dist[i][k] != INF && dist[k][j] != INF
 *
 * CASOS BORDE:
 *   - Grafo con 1 vértice
 *   - Vértices inalcanzables (dist queda INF)
 *   - Múltiples aristas entre el mismo par (tomar la de menor peso)
 *   - Grafo desconexo
 */
public class Ej04_FloydWarshall {

    static final int INF = Integer.MAX_VALUE / 2;

    /**
     * Ejecuta Floyd-Warshall in-place sobre la matriz de distancias.
     * Al finalizar, dist[i][j] contiene la distancia mínima entre i y j.
     */
    public static void floydWarshall(int[][] dist) {
        int n = dist.length;
        // TODO: implementar Floyd-Warshall
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        int n = 4;
        int[][] dist = {
            {0, 3, 8, INF},
            {INF, 0, 1, 4},
            {INF, INF, 0, 2},
            {INF, INF, INF, 0}
        };

        floydWarshall(dist);

        System.out.println("=== Ej04: Floyd-Warshall ===");
        System.out.println("Matriz de distancias mínimas:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String d = (dist[i][j] == INF) ? "INF" : String.valueOf(dist[i][j]);
                System.out.printf("%4s ", d);
            }
            System.out.println();
        }

        boolean ok = dist[0][0] == 0 && dist[0][1] == 3
                && dist[0][2] == 4 && dist[0][3] == 6
                && dist[1][3] == 3 && dist[2][3] == 2;
        System.out.println(ok ? "✓ OK" : "✗ ERROR");
    }
}
