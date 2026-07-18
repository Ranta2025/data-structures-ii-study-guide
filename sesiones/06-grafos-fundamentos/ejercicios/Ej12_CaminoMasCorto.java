import java.util.*;

/**
 * Camino más corto en grafo NO ponderado (⭐⭐⭐⭐⭐)
 *
 * Encontrá el camino más corto entre dos vértices en un grafo
 * NO PONDERADO usando BFS.
 *
 * BFS garantiza el camino más cortO porque explora nivel por nivel:
 * la primera vez que encontrás el destino, es en la menor cantidad
 * de aristas.
 *
 * Para RECONSTRUIR el camino, guardá un arreglo 'padre[]' donde
 * padre[v] = vértice desde el cual se llegó a v por primera vez.
 * Después, caminá desde destino hasta inicio siguiendo los padres,
 * y revertí el resultado.
 */
public class Ej12_CaminoMasCorto {

    static List<Integer> caminoMasCorto(List<List<Integer>> grafo, int inicio, int destino) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        int[] padre = new int[n];
        Arrays.fill(padre, -1);
        // TODO: implementar BFS guardando padres
        // 1. BFS desde inicio hasta encontrar destino
        // 2. Si nunca se visitó el destino, devolver null (no hay camino)
        // 3. Si se visitó, reconstruir el camino desde destino hasta inicio
        //    usando el arreglo padre[], y devolverlo en orden inicio→destino
        return null;
    }

    public static void main(String[] args) {
        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < 7; i++) grafo.add(new ArrayList<>());

        // Grafo de prueba:
        // 0 — 1 — 2 — 3
        // |         |
        // 4 — 5     6
        grafo.get(0).add(1); grafo.get(1).add(0);
        grafo.get(0).add(4); grafo.get(4).add(0);
        grafo.get(1).add(2); grafo.get(2).add(1);
        grafo.get(2).add(3); grafo.get(3).add(2);
        grafo.get(2).add(6); grafo.get(6).add(2);
        grafo.get(4).add(5); grafo.get(5).add(4);

        List<Integer> camino = caminoMasCorto(grafo, 0, 6);
        System.out.println("Camino de 0 a 6: " + camino);
        System.out.println("(Esperado: [0, 1, 2, 6] — 3 aristas)");

        List<Integer> camino2 = caminoMasCorto(grafo, 4, 3);
        System.out.println("Camino de 4 a 3: " + camino2);
        System.out.println("(Esperado: [4, 0, 1, 2, 3] — 4 aristas)");

        // Camino al mismo vértice
        List<Integer> camino3 = caminoMasCorto(grafo, 0, 0);
        System.out.println("Camino de 0 a 0: " + camino3);
        System.out.println("(Esperado: [0])");

        // Camino inexistente
        List<List<Integer>> disconexo = new ArrayList<>();
        for (int i = 0; i < 4; i++) disconexo.add(new ArrayList<>());
        disconexo.get(0).add(1); disconexo.get(1).add(0);
        disconexo.get(2).add(3); disconexo.get(3).add(2);

        List<Integer> camino4 = caminoMasCorto(disconexo, 0, 3);
        System.out.println("Camino de 0 a 3 (disconexo): " + camino4);
        System.out.println("(Esperado: null)");
    }
}
