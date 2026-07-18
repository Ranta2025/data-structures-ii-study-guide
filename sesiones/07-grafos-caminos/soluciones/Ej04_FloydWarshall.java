/**
 * Ej04: Floyd-Warshall — Distancias mínimas (⭐⭐⭐) — SOLUCIÓN
 *
 * Floyd-Warshall: programación dinámica para encontrar la distancia
 * mínima entre TODOS los pares de vértices.
 *
 * Complejidad: O(V³)
 * Orden de bucles: k → i → j (¡no confundir!)
 */
public class Ej04_FloydWarshall {

    static final int INF = Integer.MAX_VALUE / 2;

    public static void floydWarshall(int[][] dist) {
        int n = dist.length;
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == INF) continue;
                    int nuevo = dist[i][k] + dist[k][j];
                    if (nuevo < dist[i][j]) {
                        dist[i][j] = nuevo;
                    }
                }
            }
        }
    }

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
        System.out.println("Matriz de distancias m\u00ednimas:");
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
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
