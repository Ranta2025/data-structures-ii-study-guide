import java.util.*;

/**
 * DFS Recursivo (⭐⭐)
 *
 * Implementá DFS (Depth-First Search) de forma RECURSIVA
 * sobre un grafo representado con lista de adyacencia.
 * El grafo es NO dirigido.
 *
 * Mostrá el orden de visita de los vértices.
 */
public class Ej03_DFSRecursivo {

    static void dfs(int v, List<List<Integer>> grafo, boolean[] visitado, List<Integer> orden) {
        // TODO: marcar v como visitado, agregarlo al orden,
        // y recursivamente visitar todos sus vecinos no visitados
    }

    static List<Integer> dfsCompleto(List<List<Integer>> grafo, int inicio) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<Integer> orden = new ArrayList<>();
        dfs(inicio, grafo, visitado, orden);
        return orden;
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new ArrayList<>());

        // Grafo de prueba:
        //   0 — 1 — 2 — 3
        //   |         |
        //   4 — 5     6
        grafo.get(0).add(1); grafo.get(1).add(0);
        grafo.get(0).add(4); grafo.get(4).add(0);
        grafo.get(1).add(2); grafo.get(2).add(1);
        grafo.get(2).add(3); grafo.get(3).add(2);
        grafo.get(2).add(6); grafo.get(6).add(2);
        grafo.get(4).add(5); grafo.get(5).add(4);

        List<Integer> orden = dfsCompleto(grafo, 0);
        System.out.println("Orden DFS desde 0: " + orden);
        System.out.println("(Debería visitar todos los vértices: 0,1,2,3,6,4,5 o similar)");

        // Prueba con grafo DISCONEXO
        List<List<Integer>> grafo2 = new ArrayList<>();
        for (int i = 0; i < 4; i++) grafo2.add(new ArrayList<>());
        grafo2.get(0).add(1); grafo2.get(1).add(0);
        grafo2.get(2).add(3); grafo2.get(3).add(2);

        List<Integer> orden2 = dfsCompleto(grafo2, 0);
        System.out.println("\nOrden DFS desde 0 (grafo disconexo): " + orden2);
        System.out.println("(Debería visitar solo {0, 1}: " + orden2);
    }
}
