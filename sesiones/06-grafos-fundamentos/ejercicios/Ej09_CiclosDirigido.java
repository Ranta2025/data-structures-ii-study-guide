import java.util.*;

/**
 * Detectar ciclos en grafo DIRIGIDO — 3 colores (⭐⭐⭐⭐)
 *
 * Determiná si un grafo DIRIGIDO tiene ciclos usando el
 * algoritmo de 3 colores:
 *
 * - Blanco (0): no visitado
 * - Gris  (1): en proceso (en el stack de recursión actual)
 * - Negro (2): procesado completamente
 *
 * Si durante DFS encontrás un vecino en estado GRIS, hay ciclo.
 * Si encontrás un vecino en estado NEGRO, no hay ciclo (es una
 * forward o cross edge, válidas en dirigidos).
 */
public class Ej09_CiclosDirigido {

    static boolean tieneCiclo(List<List<Integer>> grafo) {
        int n = grafo.size();
        int[] estado = new int[n];  // 0=blanco, 1=gris, 2=negro
        // TODO: para cada vértice blanco, ejecutar dfsCicloDirigido
        // Si devuelve true, el grafo tiene ciclo
        return false;
    }

    static boolean dfsCicloDirigido(int v, List<List<Integer>> grafo, int[] estado) {
        // TODO:
        // 1. Marcar v como GRIS (en proceso)
        // 2. Para cada vecino:
        //    a. Si está en GRIS → hay ciclo → return true
        //    b. Si está en BLANCO → llamar recursivamente.
        //       Si devuelve true, propagar true
        // 3. Marcar v como NEGRO (terminado)
        // 4. Return false
        return false;
    }

    public static void main(String[] args) {
        // Grafo SIN ciclo (DAG)
        List<List<Integer>> dag = new ArrayList<>();
        for (int i = 0; i < 5; i++) dag.add(new ArrayList<>());
        dag.get(0).add(1);
        dag.get(0).add(2);
        dag.get(1).add(3);
        dag.get(2).add(3);
        dag.get(3).add(4);
        // 0 → 1 → 3 → 4
        // ↓         ↑
        // 2 ———————┘
        System.out.println("DAG (sin ciclo): " + tieneCiclo(dag) + " (esperado: false)");

        // Grafo CON ciclo
        List<List<Integer>> conCiclo = new ArrayList<>();
        for (int i = 0; i < 4; i++) conCiclo.add(new ArrayList<>());
        conCiclo.get(0).add(1);
        conCiclo.get(1).add(2);
        conCiclo.get(2).add(3);
        conCiclo.get(3).add(0);
        // 0 → 1
        // ↑    ↓
        // 3 ← 2
        System.out.println("Grafo con ciclo: " + tieneCiclo(conCiclo) + " (esperado: true)");

        // Grafo con self-loop (lazo)
        List<List<Integer>> lazo = new ArrayList<>();
        for (int i = 0; i < 3; i++) lazo.add(new ArrayList<>());
        lazo.get(1).add(1);  // self-loop en 1
        System.out.println("Self-loop: " + tieneCiclo(lazo) + " (esperado: true)");

        // Grafo con forward edge (NO es ciclo)
        List<List<Integer>> forward = new ArrayList<>();
        for (int i = 0; i < 4; i++) forward.add(new ArrayList<>());
        forward.get(0).add(1);
        forward.get(1).add(2);
        forward.get(0).add(2);  // forward edge de 0 a 2
        // 0 → 1 → 2
        // ↓________↑  (forward, no ciclo)
        System.out.println("Forward edge (sin ciclo): " + tieneCiclo(forward) + " (esperado: false)");
    }
}
