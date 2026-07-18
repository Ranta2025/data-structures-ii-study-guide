/**
 * Ej02: Dijkstra con reconstrucción del camino (⭐⭐⭐) — SOLUCIÓN
 *
 * Dijkstra con arreglo de padres para reconstruir el camino mínimo.
 *
 * Complejidad: O((V+E) log V) para Dijkstra, O(V) para reconstruir camino.
 */
public class Ej02_DijkstraCamino {

    static class Arista {
        int destino;
        int peso;

        public Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    static class Resultado {
        int[] dist;
        int[] padre;

        Resultado(int[] dist, int[] padre) {
            this.dist = dist;
            this.padre = padre;
        }
    }

    public static Resultado dijkstra(int origen,
            java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        int[] dist = new int[n];
        int[] padre = new int[n];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        java.util.Arrays.fill(padre, -1);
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
                    padre[arista.destino] = v;
                    pq.offer(new int[]{arista.destino, nuevo});
                }
            }
        }

        return new Resultado(dist, padre);
    }

    public static java.util.List<Integer> reconstruirCamino(
            int destino, int[] padre) {
        if (padre[destino] == -1 && destino != 0) {
            return java.util.Collections.emptyList();
        }
        java.util.List<Integer> camino = new java.util.ArrayList<>();
        for (int v = destino; v != -1; v = padre[v]) {
            camino.add(v);
        }
        java.util.Collections.reverse(camino);
        return camino;
    }

    public static void main(String[] args) {
        int n = 5;
        java.util.List<java.util.List<Arista>> grafo = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new java.util.ArrayList<>());

        grafo.get(0).add(new Arista(1, 10));
        grafo.get(0).add(new Arista(2, 5));
        grafo.get(1).add(new Arista(2, 2));
        grafo.get(1).add(new Arista(3, 1));
        grafo.get(2).add(new Arista(4, 8));
        grafo.get(3).add(new Arista(4, 3));

        Resultado res = dijkstra(0, grafo);

        System.out.println("=== Ej02: Dijkstra con Camino ===");

        for (int destino = 0; destino < n; destino++) {
            String d = (res.dist[destino] == Integer.MAX_VALUE)
                    ? "INF" : String.valueOf(res.dist[destino]);
            java.util.List<Integer> camino = reconstruirCamino(destino, res.padre);
            System.out.println("0 \u2192 " + destino + " | dist=" + d
                    + " | camino=" + camino);
        }

        java.util.List<Integer> esperado = java.util.Arrays.asList(0, 2, 4);
        java.util.List<Integer> obtenido = reconstruirCamino(4, res.padre);
        boolean ok = res.dist[4] == 13 && esperado.equals(obtenido);
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
