/**
 * Ej09: Bellman-Ford para pesos negativos (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Bellman-Ford: O(V·E) para camino mínimo desde un origen.
 *
 * A diferencia de Dijkstra:
 *   ✅ Soporta pesos negativos
 *   ✅ Detecta ciclos negativos
 *   ❌ Es más lento: O(V·E)
 *
 * Algoritmo:
 *   1. V-1 veces: relajar todas las aristas
 *   2. Una extra: si alguna mejora → ciclo negativo
 */
public class Ej09_BellmanFord {

    static final int INF = Integer.MAX_VALUE / 2;

    static class Arista {
        int origen;
        int destino;
        int peso;

        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static int[] bellmanFord(
            java.util.List<Arista> aristas, int n, int origen) {
        int[] dist = new int[n];
        java.util.Arrays.fill(dist, INF);
        dist[origen] = 0;

        // V-1 iteraciones de relajación
        for (int i = 0; i < n - 1; i++) {
            boolean huboCambio = false;
            for (Arista a : aristas) {
                if (dist[a.origen] != INF
                        && dist[a.origen] + a.peso < dist[a.destino]) {
                    dist[a.destino] = dist[a.origen] + a.peso;
                    huboCambio = true;
                }
            }
            if (!huboCambio) break; // early exit si ya no hay cambios
        }

        // Una iteración más para detectar ciclos negativos
        for (Arista a : aristas) {
            if (dist[a.origen] != INF
                    && dist[a.origen] + a.peso < dist[a.destino]) {
                return null; // hay ciclo negativo
            }
        }

        return dist;
    }

    public static class Resultado {
        int[] dist;
        int[] padre;

        Resultado(int[] dist, int[] padre) {
            this.dist = dist;
            this.padre = padre;
        }
    }

    public static Resultado bellmanFordConCamino(
            java.util.List<Arista> aristas, int n, int origen) {
        int[] dist = new int[n];
        int[] padre = new int[n];
        java.util.Arrays.fill(dist, INF);
        java.util.Arrays.fill(padre, -1);
        dist[origen] = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean huboCambio = false;
            for (Arista a : aristas) {
                if (dist[a.origen] != INF
                        && dist[a.origen] + a.peso < dist[a.destino]) {
                    dist[a.destino] = dist[a.origen] + a.peso;
                    padre[a.destino] = a.origen;
                    huboCambio = true;
                }
            }
            if (!huboCambio) break;
        }

        for (Arista a : aristas) {
            if (dist[a.origen] != INF
                    && dist[a.origen] + a.peso < dist[a.destino]) {
                throw new RuntimeException("Ciclo negativo detectado");
            }
        }

        return new Resultado(dist, padre);
    }

    public static void main(String[] args) {
        int n = 4;
        java.util.List<Arista> aristas = new java.util.ArrayList<>();
        aristas.add(new Arista(0, 1, 4));
        aristas.add(new Arista(0, 2, 2));
        aristas.add(new Arista(1, 3, -3));
        aristas.add(new Arista(2, 3, 1));

        System.out.println("=== Ej09: Bellman-Ford ===");

        int[] dist = bellmanFord(aristas, n, 0);

        for (int i = 0; i < n; i++) {
            String d = (dist[i] == INF) ? "INF" : String.valueOf(dist[i]);
            System.out.println("dist[0\u2192" + i + "] = " + d);
        }

        boolean ok = dist[0] == 0 && dist[1] == 4 && dist[2] == 2 && dist[3] == 1;
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");

        // Probar detección de ciclo negativo
        System.out.println("\n--- Prueba con ciclo negativo ---");
        java.util.List<Arista> aristasConCiclo = new java.util.ArrayList<>();
        aristasConCiclo.add(new Arista(0, 1, 1));
        aristasConCiclo.add(new Arista(1, 2, 2));
        aristasConCiclo.add(new Arista(2, 0, -6));

        int[] distCiclo = bellmanFord(aristasConCiclo, 3, 0);
        System.out.println("Con ciclo negativo: "
                + (distCiclo == null ? "null (detectado)" : "NO detectado"));
        boolean ok2 = distCiclo == null;
        System.out.println(ok2 ? "\u2713 OK" : "\u2717 ERROR");
    }
}
