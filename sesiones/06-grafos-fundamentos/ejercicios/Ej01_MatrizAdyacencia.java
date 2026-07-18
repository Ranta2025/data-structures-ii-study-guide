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
            // TODO: inicializar la matriz de adyacencia de n x n
        }

        public void agregarArista(int u, int v) {
            // TODO: marcar adj[u][v] y adj[v][u] como true (no dirigido)
        }

        public boolean existeArista(int u, int v) {
            // TODO: devolver true si hay arista entre u y v
            return false;
        }

        public String obtenerVecinos(int v) {
            // TODO: devolver una representación en String de los vecinos de v
            // Ejemplo: "2, 5, 7"
            return "";
        }

        public int cantidadVertices() {
            return n;
        }

        @Override
        public String toString() {
            // TODO: devolver una representación tipo matriz del grafo
            // Ejemplo:
            //   0 1 2 3
            // 0 . T . .
            // 1 T . T T
            // 2 . T . .
            // 3 . T . .
            return "";
        }
    }

    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz(5);

        // Grafo de prueba:
        //   0 — 1 — 2
        //       |
        //       3 — 4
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
