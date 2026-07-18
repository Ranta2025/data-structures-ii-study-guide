/**
 * Ej07: Comparar Dijkstra vs Floyd-Warshall (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Generación de grafos aleatorios y comparación experimental de tiempos
 * entre Dijkstra V veces y Floyd-Warshall.
 *
 * En grafos DISPERSOS (E ≈ V), Dijkstra V veces suele ganar.
 * En grafos DENSOS (E ≈ V²), Floyd-Warshall puede ser mejor porque
 * tiene menor overhead constante.
 */
public class Ej07_CompararDijkstraFloyd {

    static final int INF = Integer.MAX_VALUE / 2;

    static class Arista {
        int destino;
        int peso;

        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static java.util.List<java.util.List<Arista>> generarGrafo(
            int n, double densidad, int maxPeso) {
        java.util.List<java.util.List<Arista>> grafo = new java.util.ArrayList<>();
        java.util.Random rnd = new java.util.Random(42);

        for (int i = 0; i < n; i++)
            grafo.add(new java.util.ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && rnd.nextDouble() < densidad) {
                    int peso = rnd.nextInt(maxPeso) + 1;
                    grafo.get(i).add(new Arista(j, peso));
                }
            }
        }

        return grafo;
    }

    public static int[][] toMatriz(java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++) {
            java.util.Arrays.fill(matriz[i], INF);
            matriz[i][i] = 0;
            for (Arista a : grafo.get(i))
                matriz[i][a.destino] = Math.min(matriz[i][a.destino], a.peso);
        }
        return matriz;
    }

    public static int[] dijkstra(int origen,
            java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        int[] dist = new int[n];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        dist[origen] = 0;

        java.util.PriorityQueue<int[]> pq = new java.util.PriorityQueue<>(
                (a, b) -> a[1] - b[1]);
        pq.offer(new int[]{origen, 0});

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int v = actual[0], d = actual[1];
            if (d > dist[v]) continue;
            for (Arista arista : grafo.get(v)) {
                int nuevo = d + arista.peso;
                if (nuevo < dist[arista.destino]) {
                    dist[arista.destino] = nuevo;
                    pq.offer(new int[]{arista.destino, nuevo});
                }
            }
        }

        return dist;
    }

    public static void floydWarshall(int[][] dist) {
        int n = dist.length;
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                if (dist[i][k] != INF)
                    for (int j = 0; j < n; j++)
                        if (dist[k][j] != INF) {
                            int nuevo = dist[i][k] + dist[k][j];
                            if (nuevo < dist[i][j])
                                dist[i][j] = nuevo;
                        }
    }

    public static long medirTiempo(Runnable tarea) {
        long inicio = System.nanoTime();
        tarea.run();
        long fin = System.nanoTime();
        return (fin - inicio) / 1_000_000; // ms
    }

    public static void main(String[] args) {
        int[] tamanios = {10, 50, 100, 200};
        double densidad = 0.3;
        int maxPeso = 100;

        System.out.println("=== Ej07: Dijkstra vs Floyd-Warshall ===");
        System.out.println("Densidad: " + densidad);
        System.out.printf("%-10s %-22s %-22s %-15s%n",
                "Vertices", "Dijkstra (V veces) ms", "Floyd-Warshall ms", "Ganador");
        System.out.println("-".repeat(75));

        for (int n : tamanios) {
            var grafo = generarGrafo(n, densidad, maxPeso);
            int[][] matriz = toMatriz(grafo);

            long tiempoDijkstra = medirTiempo(() -> {
                for (int i = 0; i < n; i++)
                    dijkstra(i, grafo);
            });

            long tiempoFloyd = medirTiempo(() -> {
                int[][] copia = new int[n][n];
                for (int i = 0; i < n; i++)
                    System.arraycopy(matriz[i], 0, copia[i], 0, n);
                floydWarshall(copia);
            });

            String ganador = tiempoDijkstra < tiempoFloyd ? "Dijkstra" : "Floyd";
            System.out.printf("%-10d %-22d %-22d %-15s%n",
                    n, tiempoDijkstra, tiempoFloyd, ganador);
        }

        System.out.println("\nNOTA: En grafos dispersos (E \u2248 V), Dijkstra V veces"
                + " suele ganar. En densos (E \u2248 V\u00b2), gana Floyd.");
    }
}
