/**
 * Ej01: Dijkstra — Camino mínimo desde un origen (⭐⭐) — SOLUCIÓN
 *
 * Implementación clásica de Dijkstra con PriorityQueue.
 * Solo distancias, sin reconstrucción de camino.
 *
 * Complejidad: O((V+E) log V)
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

    public static void main(String[] args) {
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
            System.out.println("dist[0\u2192" + i + "] = " + d);
        }

        boolean ok = dist[0] == 0 && dist[1] == 4 && dist[2] == 1
                && dist[3] == 6 && dist[4] == 7;
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
