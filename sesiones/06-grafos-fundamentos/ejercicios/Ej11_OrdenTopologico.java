import java.util.*;

/**
 * Orden Topológico con DFS (⭐⭐⭐⭐⭐)
 *
 * Implementá el orden topológico de un grafo DIRIGIDO ACÍCLICO (DAG)
 * usando DFS.
 *
 * La clave: apilar el vértice cuando TERMINÁS de procesar todos sus
 * vecinos (post-order). Al final, la pila tiene el orden inverso:
 * desapilando obtenés el orden topológico.
 */
public class Ej11_OrdenTopologico {

    static List<Integer> ordenTopologico(List<List<Integer>> grafo) {
        int n = grafo.size();
        boolean[] visitado = new boolean[n];
        Deque<Integer> pila = new ArrayDeque<>();  // la usamos como pila

        // TODO: para cada vértice no visitado, ejecutar dfs
        // Al final, desapilar todo y devolverlo como List<Integer>

        return new ArrayList<>();
    }

    static void dfs(int v, List<List<Integer>> grafo, boolean[] visitado, Deque<Integer> pila) {
        // TODO: marcar v como visitado
        // Visitar recursivamente vecinos NO visitados
        // Al SALIR (después del loop), apilar v
    }

    public static void main(String[] args) {
        // DAG de prueba:
        // 5 → 0 ← 4
        // ↓       ↓
        // 2 → 3 → 1
        List<List<Integer>> dag = new ArrayList<>();
        for (int i = 0; i < 6; i++) dag.add(new ArrayList<>());
        dag.get(5).add(0);
        dag.get(5).add(2);
        dag.get(4).add(0);
        dag.get(4).add(1);
        dag.get(2).add(3);
        dag.get(3).add(1);

        List<Integer> orden = ordenTopologico(dag);
        System.out.println("Orden topológico: " + orden);

        // Verificación: toda arista u→v debe cumplir que u está antes que v
        System.out.println("\nVerificación de aristas:");
        boolean correcto = true;
        for (int u = 0; u < dag.size(); u++) {
            for (int v : dag.get(u)) {
                int idxU = orden.indexOf(u);
                int idxV = orden.indexOf(v);
                boolean ok = idxU < idxV;
                System.out.println("  " + u + " → " + v + ": " + (ok ? "✓" : "✗"));
                if (!ok) correcto = false;
            }
        }
        System.out.println("\n¿Orden correcto?: " + correcto + " (esperado: true)");

        // DAG de prerrequisitos
        // Para cursar 3 necesitás 1 y 2. Para 2 necesitás 1. Para 4 necesitás 3.
        // 1 → 2 → 3 → 4
        //     ↓
        //     3
        List<List<Integer>> cursos = new ArrayList<>();
        for (int i = 0; i < 5; i++) cursos.add(new ArrayList<>());
        cursos.get(1).add(2);
        cursos.get(1).add(3);
        cursos.get(2).add(3);
        cursos.get(3).add(4);

        List<Integer> ordenCursos = ordenTopologico(cursos);
        System.out.println("\nOrden de cursos (1..4): " + ordenCursos);
        System.out.println("(1 debe estar antes que 2 y 3; 2 antes que 3; 3 antes que 4)");
    }
}
