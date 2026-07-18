import java.util.*;

/**
 * Componentes Conexas (⭐⭐⭐)
 *
 * Encontrá todas las componentes conexas de un grafo NO dirigido.
 * Una componente conexa es un subgrafo maximal donde todos los
 * vértices están conectados entre sí.
 *
 * Devolvé una lista de listas, donde cada lista interna es una
 * componente conexa (los vértices que la forman).
 *
 * Estrategia: ejecutar DFS/BFS desde cada vértice no visitado.
 * Cada vez que arrancás un nuevo DFS, encontrás una nueva componente.
 */
public class Ej07_ComponentesConexas {

    static List<List<Integer>> encontrarComponentes(List<List<Integer>> grafo) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<List<Integer>> componentes = new ArrayList<>();
        // TODO: para cada vértice no visitado, arrancar DFS,
        // recolectar todos los vértices de esa componente,
        // y agregarlos a 'componentes'
        return componentes;
    }

    // Modificá este helper para que recolecte los vértices de la componente actual
    static void dfs(int v, List<List<Integer>> grafo, boolean[] visitado, List<Integer> componente) {
        // TODO
    }

    public static void main(String[] args) {
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < 8; i++) grafo.add(new ArrayList<>());

        // Grafo de prueba:
        // Componente 1: {0, 1, 2}
        // Componente 2: {3, 4}
        // Componente 3: {5, 6, 7}
        grafo.get(0).add(1); grafo.get(1).add(0);
        grafo.get(1).add(2); grafo.get(2).add(1);
        grafo.get(3).add(4); grafo.get(4).add(3);
        grafo.get(5).add(6); grafo.get(6).add(5);
        grafo.get(6).add(7); grafo.get(7).add(6);

        List<List<Integer>> componentes = encontrarComponentes(grafo);
        System.out.println("Componentes conexas:");
        for (int i = 0; i < componentes.size(); i++) {
            System.out.println("  Componente " + (i + 1) + ": " + componentes.get(i));
        }
        System.out.println("Cantidad: " + componentes.size() + " (esperado: 3)");

        // Verificaciones
        System.out.println("\nVerificaciones:");
        int totalVertices = componentes.stream().mapToInt(List::size).sum();
        System.out.println("Total vértices: " + totalVertices + " (esperado: 8)");
    }
}
