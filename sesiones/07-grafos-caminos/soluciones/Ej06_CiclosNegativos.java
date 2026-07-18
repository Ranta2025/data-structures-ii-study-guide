/**
 * Ej06: Detectar ciclos negativos con Floyd-Warshall (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Después de Floyd-Warshall, si dist[i][i] < 0, hay un ciclo negativo
 * alcanzable desde i (o i mismo pertenece a un ciclo negativo).
 *
 * Esto funciona porque usar i como origen y destino, pasar por k intermedios,
 * si el camino mínimo de i a i es negativo, es porque hay un ciclo que
 * suma negativo.
 *
 * Complejidad: O(V³) para FW, O(V) para detectar.
 */
public class Ej06_CiclosNegativos {

    static final int INF = Integer.MAX_VALUE / 2;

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

    public static boolean hayCicloNegativo(int[][] dist) {
        for (int i = 0; i < dist.length; i++)
            if (dist[i][i] < 0)
                return true;
        return false;
    }

    public static java.util.List<Integer> verticesEnCicloNegativo(int[][] dist) {
        java.util.List<Integer> resultado = new java.util.ArrayList<>();
        for (int i = 0; i < dist.length; i++)
            if (dist[i][i] < 0)
                resultado.add(i);
        return resultado;
    }

    public static void main(String[] args) {
        // Grafo CON ciclo negativo
        int n = 3;
        int[][] dist1 = {
            {0, 1, INF},
            {INF, 0, 2},
            {-6, INF, 0}
        };

        floydWarshall(dist1);

        System.out.println("=== Ej06: Detecci\u00f3n de Ciclos Negativos ===");
        System.out.println("Grafo 1 (con ciclo negativo):");
        System.out.println("Hay ciclo negativo? " + hayCicloNegativo(dist1));
        System.out.println("V\u00e9rtices: " + verticesEnCicloNegativo(dist1));

        // Grafo SIN ciclo negativo
        int[][] dist2 = {
            {0, 4, INF},
            {INF, 0, 3},
            {2, INF, 0}
        };

        floydWarshall(dist2);

        System.out.println("\nGrafo 2 (sin ciclo negativo):");
        System.out.println("Hay ciclo negativo? " + hayCicloNegativo(dist2));
        System.out.println("V\u00e9rtices: " + verticesEnCicloNegativo(dist2));

        boolean ok = hayCicloNegativo(dist1) && !hayCicloNegativo(dist2);
        System.out.println(ok ? "\u2713 OK" : "\u2717 ERROR");
    }
}
