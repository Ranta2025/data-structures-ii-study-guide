/**
 * Ej07: Comparar Dijkstra vs Floyd-Warshall (⭐⭐⭐⭐⭐)
 *
 * Generar grafos aleatorios y medir los tiempos de ejecución de Dijkstra
 * (aplicado desde cada vértice como origen) vs Floyd-Warshall para
 * distinto número de vértices.
 *
 * Esto demuestra experimentalmente por qué Dijkstra (V veces) puede ser
 * mejor que Floyd-Warshall en grafos DISPERSOS, pero peor en grafos DENSOS.
 *
 * Objetivos:
 *   1. Implementar generación de grafos aleatorios ponderados
 *   2. Para V = {10, 50, 100, 200, 500} (o hasta que tarde mucho):
 *      a. Medir tiempo de Dijkstra desde CADA vértice (V veces)
 *      b. Medir tiempo de Floyd-Warshall (1 vez)
 *   3. Mostrar tabla comparativa
 *
 * Pistas:
 *   - Usá System.nanoTime() para mediciones precisas
 *   - Densidad fija: por ej, probabilidad de arista = 0.3 (30% de densidad)
 *   - Pesos aleatorios entre 1 y 100
 *   - Dijkstra V veces = O(V (V+E) log V), Floyd = O(V³)
 *
 * CASOS BORDE:
 *   - V = 1 (el más chico posible)
 *   - Grafo completamente conectado (densidad = 1.0)
 *   - Grafo muy disperso (densidad = 0.05)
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

    /**
     * Genera un grafo aleatorio con n vértices y densidad dada.
     * @param n cantidad de vértices
     * @param densidad probabilidad de que exista una arista (0.0 a 1.0)
     * @param maxPeso peso máximo de las aristas (mínimo 1)
     */
    public static java.util.List<java.util.List<Arista>> generarGrafo(
            int n, double densidad, int maxPeso) {
        java.util.List<java.util.List<Arista>> grafo = new java.util.ArrayList<>();
        java.util.Random rnd = new java.util.Random(42); // seed fija para reproducibilidad
        // TODO: generar el grafo aleatorio
        return grafo;
    }

    /**
     * Convierte lista de adyacencia a matriz de adyacencia.
     */
    public static int[][] toMatriz(java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        int[][] matriz = new int[n][n];
        // TODO: convertir
        return matriz;
    }

    /**
     * Dijkstra desde un solo origen (copia de Ej01).
     */
    public static int[] dijkstra(int origen,
            java.util.List<java.util.List<Arista>> grafo) {
        int n = grafo.size();
        // TODO: implementar Dijkstra
        return null;
    }

    /**
     * Floyd-Warshall (copia de Ej04).
     */
    public static void floydWarshall(int[][] dist) {
        int n = dist.length;
        // TODO: implementar Floyd-Warshall
    }

    /**
     * Mide tiempo de ejecución de una tarea en milisegundos.
     */
    public static long medirTiempo(Runnable tarea) {
        // TODO: medir con System.nanoTime()
        return 0;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        int[] tamanios = {10, 50, 100, 200};
        double densidad = 0.3;
        int maxPeso = 100;

        System.out.println("=== Ej07: Dijkstra vs Floyd-Warshall ===");
        System.out.println("Densidad: " + densidad);
        System.out.printf("%-10s %-20s %-20s %-15s%n",
                "Vértices", "Dijkstra (V veces) ms", "Floyd-Warshall ms", "Ganador");
        System.out.println("-".repeat(70));

        for (int n : tamanios) {
            var grafo = generarGrafo(n, densidad, maxPeso);
            int[][] matriz = toMatriz(grafo);

            // Medir Dijkstra V veces
            long tiempoDijkstra = medirTiempo(() -> {
                for (int i = 0; i < n; i++) dijkstra(i, grafo);
            });

            // Medir Floyd-Warshall (1 vez)
            long tiempoFloyd = medirTiempo(() -> {
                int[][] copia = new int[n][n];
                for (int i = 0; i < n; i++)
                    System.arraycopy(matriz[i], 0, copia[i], 0, n);
                floydWarshall(copia);
            });

            String ganador = tiempoDijkstra < tiempoFloyd ? "Dijkstra" : "Floyd";
            System.out.printf("%-10d %-20d %-20d %-15s%n",
                    n, tiempoDijkstra, tiempoFloyd, ganador);
        }

        System.out.println("\nNOTA: En grafos dispersos (E ≈ V), Dijkstra V veces"
                + " suele ganar. En densos (E ≈ V²), gana Floyd.");
    }
}
