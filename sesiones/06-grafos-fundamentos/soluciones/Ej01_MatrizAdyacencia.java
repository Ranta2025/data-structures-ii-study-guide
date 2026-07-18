/**
 * Matriz de Adyacencia (⭐)
 *
 * Implementá un grafo NO dirigido usando una matriz de adyacencia.
 * Incluí métodos para: agregarArista, existeArista, obtenerVecinos,
 * cantidadVertices y una representación como String.
 *
 * Después probalo con el grafo del ejemplo.
 */
public class Ej01_MatrizAdyacencia {

    static class GrafoMatriz {
        private boolean[][] adj;
        private int n;

        public GrafoMatriz(int n) {
            this.n = n;
            this.adj = new boolean[n][n];
        }

        public void agregarArista(int u, int v) {
            adj[u][v] = true;
            adj[v][u] = true;
        }

        public boolean existeArista(int u, int v) {
            return adj[u][v];
        }

        public String obtenerVecinos(int v) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (adj[v][i]) {
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(i);
                }
            }
            return sb.toString();
        }

        public int cantidadVertices() {
            return n;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("  ");
            for (int i = 0; i < n; i++) sb.append(i).append(" ");
            sb.append("\n");
            for (int i = 0; i < n; i++) {
                sb.append(i).append(" ");
                for (int j = 0; j < n; j++) {
                    sb.append(adj[i][j] ? "T " : ". ");
                }
                sb.append("\n");
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz(5);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(3, 4);

        System.out.println("=== Matriz de Adyacencia ===");
        System.out.println(grafo);

        System.out.println("¿Arista 0-1?: " + grafo.existeArista(0, 1) + " (esperado: true)");
        System.out.println("¿Arista 2-3?: " + grafo.existeArista(2, 3) + " (esperado: false)");
        System.out.println("Vecinos de 1: " + grafo.obtenerVecinos(1) + " (esperado: 0, 2, 3)");
        System.out.println("Vecinos de 4: " + grafo.obtenerVecinos(4) + " (esperado: 3)");
        System.out.println("Cant. vértices: " + grafo.cantidadVertices() + " (esperado: 5)");
    }
}
