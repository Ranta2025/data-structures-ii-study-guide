import java.util.*;

/**
 * BFS (⭐⭐)
 *
 * Implementá BFS (Breadth-First Search) sobre un grafo
 * representado con lista de adyacencia.
 * El grafo es NO dirigido.
 */
public class Ej05_BFS {

    static List<Integer> bfs(List<List<Integer>> grafo, int inicio) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<Integer> orden = new ArrayList<>();
        Queue<Integer> cola = new LinkedList<>();

        cola.add(inicio);
        visitado[inicio] = true;

        while (!cola.isEmpty()) {
            int v = cola.poll();
            orden.add(v);
            for (int vecino : grafo.get(v)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return orden;
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new ArrayList<>());

        grafo.get(0).add(1); grafo.get(1).add(0);
        grafo.get(0).add(4); grafo.get(4).add(0);
        grafo.get(1).add(2); grafo.get(2).add(1);
        grafo.get(2).add(3); grafo.get(3).add(2);
        grafo.get(2).add(6); grafo.get(6).add(2);
        grafo.get(4).add(5); grafo.get(5).add(4);

        List<Integer> orden = bfs(grafo, 0);
        System.out.println("Orden BFS desde 0: " + orden);
        System.out.println("(Esperado: [0, 1, 4, 2, 5, 3, 6] o similar por niveles)");

        System.out.println("\nNota: BFS visita nivel por nivel.");
        System.out.println("Nivel 0: {0}");
        System.out.println("Nivel 1: {1, 4}");
        System.out.println("Nivel 2: {2, 5}");
        System.out.println("Nivel 3: {3, 6}");
    }
}
