import java.util.*;

/**
 * DFS Iterativo (⭐⭐)
 *
 * Implementá DFS (Depth-First Search) de forma ITERATIVA
 * usando una pila explícita (Stack o Deque).
 * El grafo es NO dirigido.
 */
public class Ej04_DFSIterativo {

    static List<Integer> dfsIterativo(List<List<Integer>> grafo, int inicio) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<Integer> orden = new ArrayList<>();
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(inicio);

        while (!pila.isEmpty()) {
            int v = pila.pop();
            if (!visitado[v]) {
                visitado[v] = true;
                orden.add(v);
                for (int vecino : grafo.get(v)) {
                    if (!visitado[vecino]) {
                        pila.push(vecino);
                    }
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

        List<Integer> orden = dfsIterativo(grafo, 0);
        System.out.println("Orden DFS iterativo desde 0: " + orden);
        System.out.println("(Debería visitar todos, pero el orden puede diferir del recursivo)");
        System.out.println("Cantidad visitados: " + orden.size() + " (esperado: 7)");
    }
}
