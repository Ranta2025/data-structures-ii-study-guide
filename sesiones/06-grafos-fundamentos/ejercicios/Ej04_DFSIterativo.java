import java.util.*;

/**
 * DFS Iterativo (⭐⭐)
 *
 * Implementá DFS (Depth-First Search) de forma ITERATIVA
 * usando una pila explícita (Stack o Deque).
 * El grafo es NO dirigido.
 *
 * Mostrá el orden de visita de los vértices.
 *
 * IMPORTANTE: La versión iterativa con pila tiene un detalle:
 * si marcás visitado al hacer pop (en vez de al push), algunos
 * vértices pueden procesarse MÚLTIPLES VECES (aunque no sus
 * vecinos). La forma correcta es marcar al hacer pop, o bien
 * marcar al push y controlar duplicados.
 */
public class Ej04_DFSIterativo {

    static List<Integer> dfsIterativo(List<List<Integer>> grafo, int inicio) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<Integer> orden = new ArrayList<>();
        // TODO: implementar DFS iterativo con pila explícita
        // 1. Crear una pila (Stack<Integer> o ArrayDeque<Integer>)
        // 2. Apilar el vértice inicial
        // 3. Mientras la pila no esté vacía:
        //    a. Desapilar un vértice v
        //    b. Si v no está visitado, marcarlo, agregarlo al orden,
        //       y apilar todos sus vecinos NO visitados
        return orden;
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < n; i++) grafo.add(new ArrayList<>());

        // Mismo grafo que DFS recursivo:
        //   0 — 1 — 2 — 3
        //   |         |
        //   4 — 5     6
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
