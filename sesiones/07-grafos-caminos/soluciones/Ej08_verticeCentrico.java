/**
 * Ej08: Vértice "más céntrico" con Floyd-Warshall (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * El vértice que minimiza la suma de distancias a todos los demás se
 * conoce como el que tiene mínima "closeness centrality".
 *
 * Se resuelve con Floyd-Warshall + sumas por fila.
 *
 * Complejidad: O(V³) para FW, O(V²) para sumar.
 */
public class Ej08_verticeCentrico {

    static final int INF = Integer.MAX_VALUE / 2;

    public static int verticeCentrico(int[][] grafo) {
        int n = grafo.length;
        int[][] dist = new int[n][];
        for (int i = 0; i < n; i++)
            dist[i] = grafo[i].clone();

        // Floyd-Warshall
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                if (dist[i][k] != INF)
                    for (int j = 0; j < n; j++)
                        if (dist[k][j] != INF) {
                            int nuevo = dist[i][k] + dist[k][j];
                            if (nuevo < dist[i][j])
                                dist[i][j] = nuevo;
                        }

        int[] sumas = sumasDistancias(dist);

        int minimo = Integer.MAX_VALUE;
        int centro = -1;

        for (int i = 0; i < n; i++) {
            if (sumas[i] >= INF) continue;
            if (sumas[i] < minimo) {
                minimo = sumas[i];
                centro = i;
            }
        }

        return centro;
    }

    public static int[] sumasDistancias(int[][] dist) {
        int n = dist.length;
        int[] sumas = new int[n];
        for (int i = 0; i < n; i++) {
            int suma = 0;
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    if (dist[i][j] >= INF) {
                        suma = INF;
                        break;
                    }
                    suma += dist[i][j];
                }
            }
            sumas[i] = suma;
        }
        return sumas;
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] grafo = {
            {0, 3, INF, 4, INF},
            {3, 0, 2, INF, 1},
            {INF, 2, 0, INF, 3},
            {4, INF, INF, 0, 5},
            {INF, 1, 3, 5, 0}
        };

        System.out.println("=== Ej08: V\u00e9rtice m\u00e1s c\u00e9ntrico ===");

        int centro = verticeCentrico(grafo);
        System.out.println("V\u00e9rtice m\u00e1s c\u00e9ntrico: " + centro);

        int[][] dist = new int[n][];
        for (int i = 0; i < n; i++)
            dist[i] = grafo[i].clone();
        Ej04_FloydWarshall.floydWarshall(dist);

        int[] sumas = sumasDistancias(dist);
        for (int i = 0; i < n; i++) {
            System.out.println("suma[" + i + "] = " + sumas[i]);
        }

        boolean ok = centro == 1 || centro == 4;
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
