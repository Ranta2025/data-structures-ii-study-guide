/**
 * Ej09: Bellman-Ford para pesos negativos (⭐⭐⭐⭐⭐)
 *
 * Implementar el algoritmo de Bellman-Ford para encontrar caminos mínimos
 * desde un origen en grafos que PUEDEN tener pesos negativos.
 *
 * A diferencia de Dijkstra, Bellman-Ford:
 *   ✅ Soporta pesos negativos
 *   ✅ Detecta ciclos negativos
 *   ❌ Es más lento: O(V·E)
 *
 * El algoritmo:
 *   1. Inicializar dist[origen] = 0, dist[demás] = INF
 *   2. Repetir V-1 veces: relajar TODAS las aristas
 *   3. Una vez más: si alguna arista se puede relajar → hay ciclo negativo
 *
 * Diagrama del grafo de prueba (con pesos negativos):
 *
 *    (0)───4───>(1)
 *     |         |
 *     2        -3
 *     |         |
 *     v         v
 *    (2)───1───>(3)
 *
 * Aristas:
 *   0 → 1 (4), 0 → 2 (2)
 *   1 → 3 (-3)
 *   2 → 3 (1)
 *
 * Distancias esperadas desde 0:
 *   dist[0] = 0
 *   dist[1] = 4
 *   dist[2] = 2
 *   dist[3] = 1  (0→2→3 = 2+1, o 0→1→3 = 4+(-3) = 1)
 *
 * Pistas:
 *   - Necesitás la lista de aristas como tuplas (origen, destino, peso)
 *   - Para detectar ciclo negativo: después de V-1 iteraciones, hacé una más
 *   - Si en esa extra iteración alguna distancia mejora → hay ciclo negativo
 *
 * CASOS BORDE:
 *   - Grafo con ciclo negativo (lanzar excepción o devolver null)
 *   - Vértices inalcanzables
 *   - Origen == destino
 *   - Grafo con un solo vértice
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

    /**
     * Bellman-Ford para camino mínimo desde un origen.
     *
     * @param aristas lista de todas las aristas del grafo
     * @param n cantidad de vértices
     * @param origen vértice origen
     * @return arreglo de distancias, o null si hay ciclo negativo
     */
    public static int[] bellmanFord(java.util.List<Arista> aristas, int n, int origen) {
        // TODO: implementar Bellman-Ford
        return null;
    }

    /**
     * Versión con detección de ciclo negativo + reconstruction de camino.
     * Lanza RuntimeException si hay ciclo negativo.
     */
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
        // TODO: implementar con padres y detección de ciclo negativo
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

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
            System.out.println("dist[0→" + i + "] = " + d);
        }

        boolean ok = dist[0] == 0 && dist[1] == 4 && dist[2] == 2 && dist[3] == 1;
        System.out.println(ok ? "✓ OK" : "✗ ERROR");

        // Probar detección de ciclo negativo
        System.out.println("\n--- Prueba con ciclo negativo ---");
        java.util.List<Arista> aristasConCiclo = new java.util.ArrayList<>();
        aristasConCiclo.add(new Arista(0, 1, 1));
        aristasConCiclo.add(new Arista(1, 2, 2));
        aristasConCiclo.add(new Arista(2, 0, -6)); // ciclo: 0→1→2→0 = -3

        int[] distCiclo = bellmanFord(aristasConCiclo, 3, 0);
        System.out.println("Con ciclo negativo: " + (distCiclo == null ? "null (detectado)" : "NO detectado"));
        boolean ok2 = distCiclo == null;
        System.out.println(ok2 ? "✓ OK" : "✗ ERROR");
    }
}
