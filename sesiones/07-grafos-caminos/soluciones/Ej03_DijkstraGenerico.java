/**
 * Ej03: Dijkstra Genérico con tipos numéricos (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Dijkstra genérico que funciona con Integer, Long, Double, etc.
 * Usa Double internamente para evitar problemas de arreglos genéricos
 * y suma por BinaryOperator.
 *
 * Complejidad: O((V+E) log V)
 */
public class Ej03_DijkstraGenerico<T extends Number & Comparable<T>> {

    static class Arista<T> {
        int destino;
        T peso;

        Arista(int destino, T peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static <T extends Number & Comparable<T>> Double[] dijkstra(
            int origen,
            java.util.List<java.util.List<Arista<T>>> grafo,
            java.util.function.BinaryOperator<T> sumador) {

        int n = grafo.size();
        Double[] dist = new Double[n];
        java.util.Arrays.fill(dist, Double.MAX_VALUE);
        dist[origen] = 0.0;

        java.util.PriorityQueue<double[]> pq = new java.util.PriorityQueue<>(
                (a, b) -> Double.compare(a[1], b[1]));
        pq.offer(new double[]{origen, 0.0});

        while (!pq.isEmpty()) {
            double[] actual = pq.poll();
            int v = (int) actual[0];
            double d = actual[1];

            if (d > dist[v]) continue;

            for (Arista<T> arista : grafo.get(v)) {
                double nuevo = d + arista.peso.doubleValue();
                if (nuevo < dist[arista.destino]) {
                    dist[arista.destino] = nuevo;
                    pq.offer(new double[]{arista.destino, nuevo});
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {
        // Probar con Integer
        int n = 4;
        java.util.List<java.util.List<Arista<Integer>>> grafoInt = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafoInt.add(new java.util.ArrayList<>());

        grafoInt.get(0).add(new Arista<>(1, 3));
        grafoInt.get(0).add(new Arista<>(2, 5));
        grafoInt.get(1).add(new Arista<>(2, 1));
        grafoInt.get(1).add(new Arista<>(3, 7));
        grafoInt.get(2).add(new Arista<>(3, 2));

        Double[] distInt = dijkstra(0, grafoInt, (a, b) -> a + b);

        System.out.println("=== Ej03: Dijkstra Gen\u00e9rico ===");
        for (int i = 0; i < n; i++) {
            String d = (distInt[i] == Double.MAX_VALUE) ? "INF" : String.valueOf(distInt[i]);
            System.out.println("dist[0\u2192" + i + "] = " + d);
        }

        boolean ok = distInt[0] == 0 && distInt[1] == 3
                && distInt[2] == 4 && distInt[3] == 6;
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");

        // Probar con Double
        java.util.List<java.util.List<Arista<Double>>> grafoDouble = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafoDouble.add(new java.util.ArrayList<>());

        grafoDouble.get(0).add(new Arista<>(1, 2.5));
        grafoDouble.get(0).add(new Arista<>(2, 1.3));
        grafoDouble.get(1).add(new Arista<>(3, 4.2));
        grafoDouble.get(2).add(new Arista<>(3, 3.1));

        Double[] distDouble = dijkstra(0, grafoDouble, (a, b) -> a + b);
        System.out.println("\nCon Double:");
        for (int i = 0; i < n; i++) {
            String d = (distDouble[i] == Double.MAX_VALUE) ? "INF" : String.valueOf(distDouble[i]);
            System.out.println("dist[0\u2192" + i + "] = " + d);
        }
    }
}
