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
        private java.util.List<java.util.List<Integer>> adj;
        private int n;

        public GrafoLista(int n) {
            // TODO: inicializar la lista de listas
        }

        public void agregarArista(int u, int v) {
            // TODO: agregar arista dirigida u → v
        }

        public boolean existeArista(int u, int v) {
            // TODO: devolver true si existe arista u → v
            return false;
        }

        public java.util.List<Integer> obtenerVecinos(int v) {
            return adj.get(v);
        }

        public int cantidadVertices() {
            return n;
        }

        public int obtenerGradoSalida(int v) {
            // TODO: devolver la cantidad de aristas que salen de v
            return 0;
        }

        public int obtenerGradoEntrada(int v) {
            // TODO: devolver la cantidad de aristas que llegan a v
            return 0;
        }

        @Override
        public String toString() {
            // TODO: devolver representación del grafo
            // Ejemplo:
            // 0 → [1, 2]
            // 1 → [3]
            // 2 → [3]
            // 3 → []
            return "";
        }
    }

    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista(5);

        // Grafo dirigido de prueba:
        // 0 → 1 → 3
        // ↓   ↓
        // 2 → 4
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
