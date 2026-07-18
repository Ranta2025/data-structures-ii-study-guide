import java.util.*;

/**
 * Detectar ciclos en grafo NO dirigido (⭐⭐⭐⭐)
 *
 * Determiná si un grafo NO dirigido tiene ciclos.
 *
 * Usá DFS. La clave: cuando encontrás un vecino que YA está
 * visitado y NO es el padre del vértice actual, hay un ciclo.
 *
 * Es decir: si en la recursión estás en el vértice 'v',
 * y el vecino 'u' está visitado y además u != padre(v), hay ciclo.
 */
public class Ej08_CiclosNoDirigido {

    static boolean tieneCiclo(List<List<Integer>> grafo) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        // TODO: para cada vértice no visitado, arrancar DFS pasando padre = -1
        // Si dfsTieneCiclo devuelve true, el grafo tiene ciclo
        return false;
    }

    static boolean dfsTieneCiclo(int v, int padre, List<List<Integer>> grafo, boolean[] visitado) {
        // TODO: marcar v como visitado
        // Para cada vecino:
        //   - Si no está visitado, llamar recursivamente con padre = v.
        //     Si esa llamada devuelve true, propagar true.
        //   - Si está visitado y NO es el padre → hay ciclo → devolver true
        // Si terminó de procesar todos los vecinos sin encontrar ciclo → devolver false
        return false;
    }

    public static void main(String[] args) {
        // Grafo SIN ciclo (un árbol)
        List<List<Integer>> sinCiclo = new ArrayList<>();
        for (int i = 0; i < 5; i++) sinCiclo.add(new ArrayList<>());
        sinCiclo.get(0).add(1); sinCiclo.get(1).add(0);
        sinCiclo.get(1).add(2); sinCiclo.get(2).add(1);
        sinCiclo.get(1).add(3); sinCiclo.get(3).add(1);
        sinCiclo.get(3).add(4); sinCiclo.get(4).add(3);
        // 0 — 1 — 2
        //     |
        //     3 — 4

        System.out.println("Grafo SIN ciclo: " + tieneCiclo(sinCiclo) + " (esperado: false)");

        // Grafo CON ciclo
        List<List<Integer>> conCiclo = new ArrayList<>();
        for (int i = 0; i < 5; i++) conCiclo.add(new ArrayList<>());
        conCiclo.get(0).add(1); conCiclo.get(1).add(0);
        conCiclo.get(1).add(2); conCiclo.get(2).add(1);
        conCiclo.get(2).add(3); conCiclo.get(3).add(2);
        conCiclo.get(3).add(4); conCiclo.get(4).add(3);
        conCiclo.get(4).add(1); conCiclo.get(1).add(4);
        // 0 — 1 — 2
        //     |    |
        //     4 — 3
        // Ciclo: 1-2-3-4-1

        System.out.println("Grafo CON ciclo: " + tieneCiclo(conCiclo) + " (esperado: true)");

        // Triángulo
        List<List<Integer>> triangulo = new ArrayList<>();
        for (int i = 0; i < 3; i++) triangulo.add(new ArrayList<>());
        triangulo.get(0).add(1); triangulo.get(1).add(0);
        triangulo.get(1).add(2); triangulo.get(2).add(1);
        triangulo.get(2).add(0); triangulo.get(0).add(2);

        System.out.println("Triángulo: " + tieneCiclo(triangulo) + " (esperado: true)");

        // Grafo vacío
        List<List<Integer>> vacio = new ArrayList<>();
        for (int i = 0; i < 3; i++) vacio.add(new ArrayList<>());
        System.out.println("Grafo vacío (3 vértices): " + tieneCiclo(vacio) + " (esperado: false)");
    }
}
