/**
 * Ej02: Dijkstra con reconstrucción del camino (⭐⭐⭐)
 *
 * Extender Dijkstra para devolver NO SOLO las distancias, sino TAMBIÉN
 * el camino mínimo desde el origen hasta un destino específico.
 *
 * Usá un arreglo padre[] que guarde el predecesor de cada vértice
 * en el camino mínimo.
 *
 * Diagrama del grafo de prueba:
 *
 *       (0)
 *      /   \
 *     10    5
 *    /       \
 *  (1)───2───(2)
 *   |         |
 *   1         8
 *   |         |
 *  (3)───3───(4)
 *
 * Aristas (dirigidas):
 *   0 → 1 (10), 0 → 2 (5)
 *   1 → 2 (2), 1 → 3 (1)
 *   2 → 4 (8)
 *   3 → 4 (3)
 *
 * Camino mínimo de 0 a 4:
 *   0 → 2 → 4 con costo 13  (NO 0 → 1 → 3 → 4 que es 14)
 *
 * Pistas:
 *   - Inicializá padre[] con -1
 *   - Cuando relajés una arista, actualizá padre[destino] = v
 *   - Para reconstruir: andá del destino hacia atrás hasta -1, luego reversá
 *
 * CASOS BORDE:
 *   - Destino inalcanzable (devolver lista vacía)
 *   - Origen == destino (camino de un solo vértice)
 *   - Múltiples caminos con igual costo (cualquiera está bien)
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

    /**
     * Ejecuta Dijkstra y devuelve distancias y padres.
     */
    public static Resultado dijkstra(int origen,
            java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        // TODO: implementar Dijkstra con padres
        return null;
    }

    /**
     * Reconstruye el camino desde origen hasta destino usando el arreglo de padres.
     * Devuelve lista vacía si el destino es inalcanzable.
     */
    public static java.util.List<Integer> reconstruirCamino(int destino, int[] padre) {
        // TODO: reconstruir camino desde destino hacia atrás
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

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
            System.out.println("0 → " + destino + " | dist=" + d
                    + " | camino=" + camino);
        }

        // Verificación
        java.util.List<Integer> esperado = java.util.Arrays.asList(0, 2, 4);
        java.util.List<Integer> obtenido = reconstruirCamino(4, res.padre);
        boolean ok = res.dist[4] == 13 && esperado.equals(obtenido);
        System.out.println(ok ? "✓ OK" : "✗ ERROR");
    }
}
