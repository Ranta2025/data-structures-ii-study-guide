/**
 * Ej08: Vértice "más céntrico" con Floyd-Warshall (⭐⭐⭐⭐)
 *
 * Dado un grafo conectado (o al menos con caminos entre todos los pares),
 * encontrar el vértice que minimiza la SUMA de distancias a todos los demás.
 * En teoría de grafos, esto es el vértice con mínima "centralidad de cercanía"
 * (closeness centrality en inglés).
 *
 * Implementación:
 *   1. Ejecutar Floyd-Warshall para obtener distancias entre todos los pares
 *   2. Para cada vértice i, calcular sumaDeDistancias[i] = sum(dist[i][j]) para j != i
 *   3. El vértice más céntrico es el que tiene la SUMA MÍNIMA
 *
 * Diagrama del grafo de prueba:
 *
 *       (0)────3────(1)────2────(2)
 *        \               \       |
 *         4               1      3
 *          \               \     |
 *           (3)────5────(4)────2─┘
 *
 * Aristas (no dirigidas — mismo peso en ambas direcciones):
 *   0-1: 3, 0-3: 4
 *   1-2: 2, 1-4: 1
 *   2-4: 3
 *   3-4: 5
 *
 * Sumas de distancias (aproximadas, calculá exacto):
 *   sum(0) = ? → mirá el resultado
 *   ...
 *   El mínimo debería ser el vértice 1 o 4.
 *
 * Pistas:
 *   - Si el grafo no es conexo, alguna suma va a tener INF → no hay céntrico
 *   - Para grafos no dirigidos, la matriz es simétrica
 *
 * CASOS BORDE:
 *   - Grafo con 1 vértice (suma = 0, es el céntrico)
 *   - Grafo desconexo (no hay vértice céntrico → devolver -1)
 *   - Empate (dos vértices con misma suma mínima → devolver cualquiera)
 */
public class Ej08_verticeCentrico {

    static final int INF = Integer.MAX_VALUE / 2;

    /**
     * Encuentra el vértice más céntrico usando Floyd-Warshall.
     * @param grafo matriz de adyacencia (pesos o INF)
     * @return el vértice que minimiza la suma de distancias, o -1 si el
     *         grafo es desconexo (alguna distancia queda INF)
     */
    public static int verticeCentrico(int[][] grafo) {
        // TODO: implementar
        return -1;
    }

    /**
     * Devuelve la suma de distancias desde cada vértice a todos los demás.
     */
    public static int[] sumasDistancias(int[][] dist) {
        // TODO: calcular suma por fila
        return null;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        int n = 5;
        int[][] grafo = {
            {0, 3, INF, 4, INF},
            {3, 0, 2, INF, 1},
            {INF, 2, 0, INF, 3},
            {4, INF, INF, 0, 5},
            {INF, 1, 3, 5, 0}
        };

        System.out.println("=== Ej08: Vértice más céntrico ===");

        int centro = verticeCentrico(grafo);
        System.out.println("Vértice más céntrico: " + centro);

        // Mostrar las sumas
        // Primero ejecutamos Floyd para tener distancias
        int n2 = grafo.length;
        int[][] dist = new int[n2][];
        for (int i = 0; i < n2; i++) dist[i] = grafo[i].clone();
        Ej04_FloydWarshall.floydWarshall(dist); // reusamos el método de Ej04

        int[] sumas = sumasDistancias(dist);
        for (int i = 0; i < n2; i++) {
            System.out.println("suma[" + i + "] = " + sumas[i]);
        }

        // Verificación: el vértice 1 o 4 debería ser el céntrico
        boolean ok = centro == 1 || centro == 4;
        System.out.println(ok ? "✓ OK" : "✗ ERROR — se esperaba 1 o 4");
    }
}
