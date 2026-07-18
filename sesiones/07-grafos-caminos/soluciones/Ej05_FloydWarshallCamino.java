/**
 * Ej05: Floyd-Warshall con reconstrucción de caminos (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Floyd-Warshall extendido con matriz next[][] para reconstruir
 * el camino mínimo entre cualquier par de vértices.
 *
 * next[i][j] = el PRIMER vértice en el camino de i a j
 * (la primera arista después de i).
 *
 * Inicialización: next[i][j] = j si hay arista directa, -1 si no.
 * Cuando encontramos un camino mejor (via k), actualizamos next[i][j] = next[i][k].
 *
 * Complejidad: O(V³) para FW, O(V) para reconstruir camino.
 */
public class Ej05_FloydWarshallCamino {

    static final int INF = Integer.MAX_VALUE / 2;

    public static int[][] floydWarshallConCamino(int[][] dist) {
        int n = dist.length;
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                next[i][j] = (dist[i][j] != INF && i != j) ? j : -1;
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == INF) continue;
                    int nuevo = dist[i][k] + dist[k][j];
                    if (nuevo < dist[i][j]) {
                        dist[i][j] = nuevo;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        return next;
    }

    public static java.util.List<Integer> reconstruirCamino(
            int i, int j, int[][] next) {
        if (next[i][j] == -1) {
            return java.util.Collections.emptyList();
        }
        java.util.List<Integer> camino = new java.util.ArrayList<>();
        camino.add(i);
        while (i != j) {
            i = next[i][j];
            camino.add(i);
        }
        return camino;
    }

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

        System.out.println("Matriz de distancias:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String d = (dist[i][j] == INF) ? "INF" : String.valueOf(dist[i][j]);
                System.out.printf("%4s ", d);
            }
            System.out.println();
        }

        System.out.println("\nCaminos:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    java.util.List<Integer> camino = reconstruirCamino(i, j, next);
                    System.out.println(i + " \u2192 " + j + ": " + camino
                            + " (costo=" + (dist[i][j] == INF ? "INF" : dist[i][j]) + ")");
                }
            }
        }

        boolean ok = dist[0][3] == 6 && dist[1][3] == 4 && dist[0][2] == 5;
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
