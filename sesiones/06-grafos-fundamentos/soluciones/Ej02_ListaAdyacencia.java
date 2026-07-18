import java.util.*;

/**
 * Lista de Adyacencia (⭐⭐)
 *
 * Implementá un grafo DIRIGIDO usando lista de adyacencia.
 * Incluí métodos para: agregarArista, existeArista, obtenerVecinos,
 * cantidadVertices, obtenerGradoEntrada, obtenerGradoSalida y toString.
 *
 * Después probalo con el grafo del ejemplo.
 */
public class Ej02_ListaAdyacencia {

    static class GrafoLista {
        private List<List<Integer>> adj;
        private int n;

        public GrafoLista(int n) {
            this.n = n;
            this.adj = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public void agregarArista(int u, int v) {
            adj.get(u).add(v);
        }

        public boolean existeArista(int u, int v) {
            return adj.get(u).contains(v);
        }

        public List<Integer> obtenerVecinos(int v) {
            return adj.get(v);
        }

        public int cantidadVertices() {
            return n;
        }

        public int obtenerGradoSalida(int v) {
            return adj.get(v).size();
        }

        public int obtenerGradoEntrada(int v) {
            int grado = 0;
            for (int i = 0; i < n; i++) {
                if (adj.get(i).contains(v)) grado++;
            }
            return grado;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append(i).append(" → ").append(adj.get(i)).append("\n");
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista(5);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(1, 4);
        grafo.agregarArista(2, 4);

        System.out.println("=== Lista de Adyacencia ===");
        System.out.println(grafo);

        System.out.println("¿Arista 0→1?: " + grafo.existeArista(0, 1) + " (esperado: true)");
        System.out.println("¿Arista 3→0?: " + grafo.existeArista(3, 0) + " (esperado: false)");
        System.out.println("Grado salida 0: " + grafo.obtenerGradoSalida(0) + " (esperado: 2)");
        System.out.println("Grado entrada 4: " + grafo.obtenerGradoEntrada(4) + " (esperado: 2)");
        System.out.println("Vecinos de 1: " + grafo.obtenerVecinos(1) + " (esperado: [3, 4])");
    }
}
