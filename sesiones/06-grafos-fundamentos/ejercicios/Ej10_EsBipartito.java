import java.util.*;

/**
 * ¿Es bipartito? (⭐⭐⭐⭐)
 *
 * Determiná si un grafo NO dirigido es bipartito.
 * Un grafo es bipartito si se pueden colorear sus vértices
 * con 2 colores (rojo y azul, 1 y -1, etc.) de forma que
 * toda arista conecte vértices de distinto color.
 *
 * Estrategia: BFS (o DFS). Asigná un color al vértice inicial.
 * Para cada vecino: si no tiene color, asignale el color opuesto.
 * Si ya tiene color y es IGUAL al actual → no es bipartito.
 *
 * OJO: el grafo puede ser disconexo, hay que procesar TODAS
 * las componentes.
 */
public class Ej10_EsBipartito {

    static boolean esBipartito(List<List<Integer>> grafo) {
        int n = grafo.size();
        int[] color = new int[n];  // 0=sin color, 1=rojo, -1=azul
        // TODO: para cada vértice sin color, asignarle color=1
        // y ejecutar BFS/DFS para colorear el resto de la componente.
        // Si hay conflicto, return false.
        return true;
    }

    static boolean bfsColorear(int inicio, List<List<Integer>> grafo, int[] color) {
        // TODO: BFS desde inicio, coloreando alternadamente
        // Si encontrás un vecino con el MISMO color → return false
        return true;
    }

    public static void main(String[] args) {
        // Grafo bipartito (un rectángulo: 4 vértices, ciclo par)
        List<List<Integer>> bipartito = new ArrayList<>();
        for (int i = 0; i < 4; i++) bipartito.add(new ArrayList<>());
        bipartito.get(0).add(1); bipartito.get(1).add(0);
        bipartito.get(1).add(2); bipartito.get(2).add(1);
        bipartito.get(2).add(3); bipartito.get(3).add(2);
        bipartito.get(3).add(0); bipartito.get(0).add(3);
        // 0 — 1
        // |   |
        // 3 — 2
        System.out.println("Ciclo par (bipartito): " + esBipartito(bipartito) + " (esperado: true)");

        // Grafo NO bipartito (triángulo)
        List<List<Integer>> triangulo = new ArrayList<>();
        for (int i = 0; i < 3; i++) triangulo.add(new ArrayList<>());
        triangulo.get(0).add(1); triangulo.get(1).add(0);
        triangulo.get(1).add(2); triangulo.get(2).add(1);
        triangulo.get(2).add(0); triangulo.get(0).add(2);
        System.out.println("Triángulo (NO bipartito): " + esBipartito(triangulo) + " (esperado: false)");

        // Grafo bipartito disconexo
        List<List<Integer>> disconexo = new ArrayList<>();
        for (int i = 0; i < 6; i++) disconexo.add(new ArrayList<>());
        disconexo.get(0).add(1); disconexo.get(1).add(0);
        disconexo.get(2).add(3); disconexo.get(3).add(2);
        disconexo.get(4).add(5); disconexo.get(5).add(4);
        System.out.println("Disconexo bipartito: " + esBipartito(disconexo) + " (esperado: true)");

        // Grafo con ciclo IMPAR (no bipartito)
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
