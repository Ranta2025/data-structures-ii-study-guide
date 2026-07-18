import java.util.*;

/**
 * ¿Es bipartito? (⭐⭐⭐⭐)
 *
 * Determiná si un grafo NO dirigido es bipartito.
 */
public class Ej10_EsBipartito {

    static boolean esBipartito(List<List<Integer>> grafo) {
        int n = grafo.size();
        int[] color = new int[n];

        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                color[i] = 1;
                if (!bfsColorear(i, grafo, color)) return false;
            }
        }
        return true;
    }

    static boolean bfsColorear(int inicio, List<List<Integer>> grafo, int[] color) {
        Queue<Integer> cola = new LinkedList<>();
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int v = cola.poll();
            for (int vecino : grafo.get(v)) {
                if (color[vecino] == 0) {
                    color[vecino] = -color[v];
                    cola.add(vecino);
                } else if (color[vecino] == color[v]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        List<List<Integer>> bipartito = new ArrayList<>();
        for (int i = 0; i < 4; i++) bipartito.add(new ArrayList<>());
        bipartito.get(0).add(1); bipartito.get(1).add(0);
        bipartito.get(1).add(2); bipartito.get(2).add(1);
        bipartito.get(2).add(3); bipartito.get(3).add(2);
        bipartito.get(3).add(0); bipartito.get(0).add(3);

        System.out.println("Ciclo par (bipartito): " + esBipartito(bipartito) + " (esperado: true)");

        List<List<Integer>> triangulo = new ArrayList<>();
        for (int i = 0; i < 3; i++) triangulo.add(new ArrayList<>());
        triangulo.get(0).add(1); triangulo.get(1).add(0);
        triangulo.get(1).add(2); triangulo.get(2).add(1);
        triangulo.get(2).add(0); triangulo.get(0).add(2);

        System.out.println("Triángulo (NO bipartito): " + esBipartito(triangulo) + " (esperado: false)");

        List<List<Integer>> disconexo = new ArrayList<>();
        for (int i = 0; i < 6; i++) disconexo.add(new ArrayList<>());
        disconexo.get(0).add(1); disconexo.get(1).add(0);
        disconexo.get(2).add(3); disconexo.get(3).add(2);
        disconexo.get(4).add(5); disconexo.get(5).add(4);

        System.out.println("Disconexo bipartito: " + esBipartito(disconexo) + " (esperado: true)");

        List<List<Integer>> cicloImpar = new ArrayList<>();
        for (int i = 0; i < 5; i++) cicloImpar.add(new ArrayList<>());
        cicloImpar.get(0).add(1); cicloImpar.get(1).add(0);
        cicloImpar.get(1).add(2); cicloImpar.get(2).add(1);
        cicloImpar.get(2).add(3); cicloImpar.get(3).add(2);
        cicloImpar.get(3).add(4); cicloImpar.get(4).add(3);
        cicloImpar.get(4).add(0); cicloImpar.get(0).add(4);

        System.out.println("Ciclo impar (NO bipartito): " + esBipartito(cicloImpar) + " (esperado: false)");
    }
}
