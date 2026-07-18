import java.util.*;
import java.util.stream.*;

/**
 * Componentes Conexas (⭐⭐⭐)
 *
 * Encontrá todas las componentes conexas de un grafo NO dirigido.
 */
public class Ej07_ComponentesConexas {

    static List<List<Integer>> encontrarComponentes(List<List<Integer>> grafo) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        List<List<Integer>> componentes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                List<Integer> componente = new ArrayList<>();
                dfs(i, grafo, visitado, componente);
                componentes.add(componente);
            }
        }
        return componentes;
    }

    static void dfs(int v, List<List<Integer>> grafo, boolean[] visitado, List<Integer> componente) {
        visitado[v] = true;
        componente.add(v);
        for (int vecino : grafo.get(v)) {
            if (!visitado[vecino]) {
                dfs(vecino, grafo, visitado, componente);
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < 8; i++) grafo.add(new ArrayList<>());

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

        System.out.println("\nVerificaciones:");
        int totalVertices = componentes.stream().mapToInt(List::size).sum();
        System.out.println("Total vértices: " + totalVertices + " (esperado: 8)");
    }
}
