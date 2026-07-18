import java.util.*;

/**
 * ¿Es conexo? (⭐⭐⭐)
 *
 * Determiná si un grafo NO dirigido es conexo.
 * Un grafo es conexo si existe un camino entre cualquier par de vértices.
 *
 * Implementalo con DFS o BFS: si desde un vértice visitás todos los demás,
 * es conexo. Si no, no lo es.
 */
public class Ej06_EsConexo {

    static boolean esConexo(List<List<Integer>> grafo) {
        // TODO: implementar usando DFS o BFS
        // Pista: arrancá DFS desde el vértice 0.
        // Si después de DFS algún vértice quedó sin visitar → no es conexo.
        return false;
    }

    // Usá este helper si querés
    static void dfs(int v, List<List<Integer>> grafo, boolean[] visitado) {
        visitado[v] = true;
        for (int vecino : grafo.get(v)) {
            if (!visitado[vecino]) {
                dfs(vecino, grafo, visitado);
            }
        }
    }

    public static void main(String[] args) {
        // Grafo CONEXO
        List<List<Integer>> conexo = new ArrayList<>();
        for (int i = 0; i < 5; i++) conexo.add(new ArrayList<>());
        conexo.get(0).add(1); conexo.get(1).add(0);
        conexo.get(1).add(2); conexo.get(2).add(1);
        conexo.get(2).add(3); conexo.get(3).add(2);
        conexo.get(3).add(4); conexo.get(4).add(3);

        System.out.println("Grafo conexo: " + esConexo(conexo) + " (esperado: true)");

        // Grafo DISCONEXO
        List<List<Integer>> disconexo = new ArrayList<>();
        for (int i = 0; i < 6; i++) disconexo.add(new ArrayList<>());
        disconexo.get(0).add(1); disconexo.get(1).add(0);
        disconexo.get(2).add(3); disconexo.get(3).add(2);
        disconexo.get(4).add(5); disconexo.get(5).add(4);
        // Componentes: {0,1}, {2,3}, {4,5}

        System.out.println("Grafo disconexo: " + esConexo(disconexo) + " (esperado: false)");

        // Grafo de 1 vértice (trivialmente conexo)
        List<List<Integer>> trivial = new ArrayList<>();
        trivial.add(new ArrayList<>());
        System.out.println("Grafo trivial (1 vértice): " + esConexo(trivial) + " (esperado: true)");

        // Grafo vacío de 3 vértices (sin aristas)
        List<List<Integer>> vacio = new ArrayList<>();
        for (int i = 0; i < 3; i++) vacio.add(new ArrayList<>());
        System.out.println("Grafo vacío (3 vértices sin aristas): " + esConexo(vacio) + " (esperado: false)");
    }
}
