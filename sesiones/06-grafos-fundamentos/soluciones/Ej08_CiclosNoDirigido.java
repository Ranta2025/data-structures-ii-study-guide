import java.util.*;

/**
 * Detectar ciclos en grafo NO dirigido (⭐⭐⭐⭐)
 *
 * Determiná si un grafo NO dirigido tiene ciclos.
 */
public class Ej08_CiclosNoDirigido {

    static boolean tieneCiclo(List<List<Integer>> grafo) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                if (dfsTieneCiclo(i, -1, grafo, visitado)) return true;
            }
        }
        return false;
    }

    static boolean dfsTieneCiclo(int v, int padre, List<List<Integer>> grafo, boolean[] visitado) {
        visitado[v] = true;
        for (int vecino : grafo.get(v)) {
            if (!visitado[vecino]) {
                if (dfsTieneCiclo(vecino, v, grafo, visitado)) return true;
            } else if (vecino != padre) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> sinCiclo = new ArrayList<>();
        for (int i = 0; i < 5; i++) sinCiclo.add(new ArrayList<>());
        sinCiclo.get(0).add(1); sinCiclo.get(1).add(0);
        sinCiclo.get(1).add(2); sinCiclo.get(2).add(1);
        sinCiclo.get(1).add(3); sinCiclo.get(3).add(1);
        sinCiclo.get(3).add(4); sinCiclo.get(4).add(3);

        System.out.println("Grafo SIN ciclo: " + tieneCiclo(sinCiclo) + " (esperado: false)");

        List<List<Integer>> conCiclo = new ArrayList<>();
        for (int i = 0; i < 5; i++) conCiclo.add(new ArrayList<>());
        conCiclo.get(0).add(1); conCiclo.get(1).add(0);
        conCiclo.get(1).add(2); conCiclo.get(2).add(1);
        conCiclo.get(2).add(3); conCiclo.get(3).add(2);
        conCiclo.get(3).add(4); conCiclo.get(4).add(3);
        conCiclo.get(4).add(1); conCiclo.get(1).add(4);

        System.out.println("Grafo CON ciclo: " + tieneCiclo(conCiclo) + " (esperado: true)");

        List<List<Integer>> triangulo = new ArrayList<>();
        for (int i = 0; i < 3; i++) triangulo.add(new ArrayList<>());
        triangulo.get(0).add(1); triangulo.get(1).add(0);
        triangulo.get(1).add(2); triangulo.get(2).add(1);
        triangulo.get(2).add(0); triangulo.get(0).add(2);

        System.out.println("Triángulo: " + tieneCiclo(triangulo) + " (esperado: true)");

        List<List<Integer>> vacio = new ArrayList<>();
        for (int i = 0; i < 3; i++) vacio.add(new ArrayList<>());
        System.out.println("Grafo vacío (3 vértices): " + tieneCiclo(vacio) + " (esperado: false)");
    }
}
