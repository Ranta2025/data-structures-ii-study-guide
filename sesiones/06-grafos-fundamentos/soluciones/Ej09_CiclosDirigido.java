import java.util.*;

/**
 * Detectar ciclos en grafo DIRIGIDO — 3 colores (⭐⭐⭐⭐)
 *
 * Determiná si un grafo DIRIGIDO tiene ciclos usando el
 * algoritmo de 3 colores.
 */
public class Ej09_CiclosDirigido {

    static boolean tieneCiclo(List<List<Integer>> grafo) {
        int n = grafo.size();
        int[] estado = new int[n];
        for (int i = 0; i < n; i++) {
            if (estado[i] == 0) {
                if (dfsCicloDirigido(i, grafo, estado)) return true;
            }
        }
        return false;
    }

    static boolean dfsCicloDirigido(int v, List<List<Integer>> grafo, int[] estado) {
        estado[v] = 1;
        for (int vecino : grafo.get(v)) {
            if (estado[vecino] == 1) return true;
            if (estado[vecino] == 0) {
                if (dfsCicloDirigido(vecino, grafo, estado)) return true;
            }
        }
        estado[v] = 2;
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> dag = new ArrayList<>();
        for (int i = 0; i < 5; i++) dag.add(new ArrayList<>());
        dag.get(0).add(1);
        dag.get(0).add(2);
        dag.get(1).add(3);
        dag.get(2).add(3);
        dag.get(3).add(4);

        System.out.println("DAG (sin ciclo): " + tieneCiclo(dag) + " (esperado: false)");

        List<List<Integer>> conCiclo = new ArrayList<>();
        for (int i = 0; i < 4; i++) conCiclo.add(new ArrayList<>());
        conCiclo.get(0).add(1);
        conCiclo.get(1).add(2);
        conCiclo.get(2).add(3);
        conCiclo.get(3).add(0);

        System.out.println("Grafo con ciclo: " + tieneCiclo(conCiclo) + " (esperado: true)");

        List<List<Integer>> lazo = new ArrayList<>();
        for (int i = 0; i < 3; i++) lazo.add(new ArrayList<>());
        lazo.get(1).add(1);
        System.out.println("Self-loop: " + tieneCiclo(lazo) + " (esperado: true)");

        List<List<Integer>> forward = new ArrayList<>();
        for (int i = 0; i < 4; i++) forward.add(new ArrayList<>());
        forward.get(0).add(1);
        forward.get(1).add(2);
        forward.get(0).add(2);

        System.out.println("Forward edge (sin ciclo): " + tieneCiclo(forward) + " (esperado: false)");
    }
}
