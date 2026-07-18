/**
 * Ej06: Detectar ciclos negativos con Floyd-Warshall (⭐⭐⭐⭐)
 *
 * Floyd-Warshall puede detectar ciclos negativos: después de ejecutar
 * el algoritmo, si algún dist[i][i] < 0, entonces existe un ciclo
 * negativo alcanzable desde el vértice i.
 *
 * Implementar:
 *   1. Floyd-Warshall (como en Ej04)
 *   2. Una función que detecte si HAY algún ciclo negativo en el grafo
 *   3. Una función que devuelva los vértices que pertenecen a ciclos negativos
 *
 * Diagrama del grafo de prueba CON ciclo negativo:
 *
 *    (0)───1───>(1)───2───>(2)
 *     ^                    |
 *     |                    |
 *     └─────────(-6)───────┘
 *
 *   Ciclo: 0 → 1 → 2 → 0 con costo total = 1 + 2 + (-6) = -3 < 0
 *
 * Otro grafo SIN ciclo negativo (para contraste):
 *
 *    (0)───4───>(1)───3───>(2)
 *     ^                    |
 *     |                    |
 *     └─────────2──────────┘
 *
 *   Ciclo: 0 → 1 → 2 → 0 con costo total = 4 + 3 + 2 = 9 > 0 ✓
 *
 * Pistas:
 *   - Después de Floyd-Warshall, revisá la diagonal
 *   - Si dist[i][i] < 0, i está en un ciclo negativo (o es alcanzable desde uno)
 *   - Usá Integer.MAX_VALUE / 2 como INF
 *
 * CASOS BORDE:
 *   - Grafo sin ciclos
 *   - Grafo con ciclo negativo pero no todos los vértices lo alcanzan
 *   - Lazo negativo (self-loop con peso negativo) → también es ciclo negativo
 */
public class Ej06_CiclosNegativos {

    static final int INF = Integer.MAX_VALUE / 2;

    /**
     * Ejecuta Floyd-Warshall in-place.
     */
    public static void floydWarshall(int[][] dist) {
        int n = dist.length;
        // TODO: implementar Floyd-Warshall
    }

    /**
     * Devuelve true si el grafo tiene al menos un ciclo negativo.
     * Pre-condición: Floyd-Warshall ya se ejecutó sobre dist.
     */
    public static boolean hayCicloNegativo(int[][] dist) {
        // TODO: revisar diagonal
        return false;
    }

    /**
     * Devuelve los vértices que están en ciclos negativos (o que son
     * alcanzables desde uno).
     * Pre-condición: Floyd-Warshall ya se ejecutó sobre dist.
     */
    public static java.util.List<Integer> verticesEnCicloNegativo(int[][] dist) {
        // TODO: recolectar vértices con dist[i][i] < 0
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // Grafo CON ciclo negativo
        int n = 3;
        int[][] dist1 = {
            {0, 1, INF},
            {INF, 0, 2},
            {-6, INF, 0}
        };

        floydWarshall(dist1);

        System.out.println("=== Ej06: Detección de Ciclos Negativos ===");
        System.out.println("Grafo 1 (con ciclo negativo):");
        System.out.println("¿Hay ciclo negativo? " + hayCicloNegativo(dist1));
        System.out.println("Vértices: " + verticesEnCicloNegativo(dist1));

        // Grafo SIN ciclo negativo
        int[][] dist2 = {
            {0, 4, INF},
            {INF, 0, 3},
            {2, INF, 0}
        };

        floydWarshall(dist2);

        System.out.println("\nGrafo 2 (sin ciclo negativo):");
        System.out.println("¿Hay ciclo negativo? " + hayCicloNegativo(dist2));
        System.out.println("Vértices: " + verticesEnCicloNegativo(dist2));

        boolean ok = hayCicloNegativo(dist1) && !hayCicloNegativo(dist2);
        System.out.println(ok ? "✓ OK" : "✗ ERROR");
    }
}
