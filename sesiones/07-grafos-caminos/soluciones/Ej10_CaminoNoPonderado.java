/**
 * Ej10: Camino más corto en grafo NO ponderado con BFS (⭐⭐⭐) — SOLUCIÓN
 *
 * BFS con arreglo de padres para encontrar camino mínimo en O(V+E).
 *
 * Recordatorio: Si el grafo no tiene pesos, BFS es ESTRICTAMENTE SUPERIOR
 * a Dijkstra (O(V+E) vs O((V+E) log V)).
 *
 * Complejidad: O(V+E)
 */
public class Ej10_CaminoNoPonderado {

    public static java.util.List<Integer> bfsCamino(
            java.util.List<java.util.List<Integer>> grafo,
            int origen, int destino) {

        if (origen < 0 || origen >= grafo.size()) {
            return java.util.Collections.emptyList();
        }

        if (origen == destino) {
            return java.util.Arrays.asList(origen);
        }

        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        int[] padre = new int[n];
        java.util.Arrays.fill(padre, -1);

        java.util.Queue<Integer> cola = new java.util.LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int v = cola.poll();

            for (int vecino : grafo.get(v)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = v;
                    if (vecino == destino) {
                        // Reconstruir camino
                        java.util.List<Integer> camino = new java.util.ArrayList<>();
                        for (int x = destino; x != -1; x = padre[x])
                            camino.add(x);
                        java.util.Collections.reverse(camino);
                        return camino;
                    }
                    cola.add(vecino);
                }
            }
        }

        return java.util.Collections.emptyList();
    }

    public static void main(String[] args) {
        int n = 7;
        java.util.List<java.util.List<Integer>> grafo = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new java.util.ArrayList<>());

        int[][] aristas = {
            {0, 1}, {0, 4},
            {1, 2}, {1, 5},
            {2, 3},
            {3, 6},
            {4, 5}
        };
        for (int[] a : aristas) {
            grafo.get(a[0]).add(a[1]);
            grafo.get(a[1]).add(a[0]);
        }

        System.out.println("=== Ej10: BFS para camino m\u00ednimo (no ponderado) ===");

        java.util.List<Integer> camino = bfsCamino(grafo, 0, 6);
        System.out.println("Camino de 0 a 6: " + camino);

        boolean ok = camino.equals(java.util.Arrays.asList(0, 1, 2, 3, 6));
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");

        java.util.List<Integer> mismo = bfsCamino(grafo, 3, 3);
        System.out.println("Camino de 3 a 3: " + mismo);
        boolean ok2 = mismo.equals(java.util.Arrays.asList(3));
        System.out.println(ok2 ? "\u2713 OK" : "\u2717 ERROR");

        System.out.println("Camino de 0 a 99: " + bfsCamino(grafo, 0, 99));
    }
}
