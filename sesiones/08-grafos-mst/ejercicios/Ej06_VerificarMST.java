/**
 * Ej06 — Verificar que un conjunto de aristas forma un MST válido
 *
 * Dificultad: ⭐⭐⭐⭐
 *
 * Dado un grafo conexo con pesos (representado como lista de adyacencia)
 * y un conjunto de aristas candidatas, determinar si ese conjunto forma
 * un MST válido.
 *
 * Un MST válido debe cumplir:
 *   1. Tener exactamente V-1 aristas
 *   2. Conectar todos los vértices (ser conexo)
 *   3. No tener ciclos (ser un árbol)
 *   4. Tener el peso total MÍNIMO posible (opcional — más difícil)
 *
 * Para esta guía, verificamos 1, 2, 3.
 *
 * Pistas:
 *   - Usá DFS/BFS desde cualquier vértice para verificar conexidad
 *   - Usá Union-Find sobre las aristas candidatas para detectar ciclos
 *   - También verificá que las aristas candidatas realmente existan en el grafo
 */
import java.util.*;

public class Ej06_VerificarMST {

    static class Arista {
        int origen, destino, peso;
        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }

    // TODO: implementar verificarMST
    public static boolean verificarMST(List<List<Arista>> grafo,
                                        List<Arista> candidatas,
                                        int V) {
        return false; // placeholder
    }

    public static List<List<Arista>> construirGrafo(int V, List<Arista> aristas) {
        List<List<Arista>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());
        for (Arista a : aristas) {
            grafo.get(a.origen).add(new Arista(a.origen, a.destino, a.peso));
            grafo.get(a.destino).add(new Arista(a.destino, a.origen, a.peso));
        }
        return grafo;
    }

    public static void main(String[] args) {
        int V = 6;
        List<Arista> todas = new ArrayList<>(Arrays.asList(
            new Arista(0, 1, 4), new Arista(0, 5, 2),
            new Arista(1, 2, 6), new Arista(1, 5, 3),
            new Arista(2, 3, 5), new Arista(2, 5, 1),
            new Arista(3, 4, 7), new Arista(3, 5, 8),
            new Arista(4, 5, 9)
        ));
        List<List<Arista>> grafo = construirGrafo(V, todas);

        // MST valido (obtenido de Kruskal): 5 aristas, sin ciclos
        List<Arista> buenMST = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(2, 3, 5),
            new Arista(3, 4, 7)
        ));
        assert verificarMST(grafo, buenMST, V) : "Este conjunto debe ser un MST válido";
        System.out.println("Buen MST: OK");

        // Demasiadas aristas (V = 6)
        List<Arista> ciclo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4),
            new Arista(3, 5, 5), new Arista(3, 4, 7)
        ));
        assert !verificarMST(grafo, ciclo, V) : "6 aristas para V=6 debe ser inválido";
        System.out.println("Demasiadas aristas: OK");

        // Tiene ciclo
        List<Arista> conCiclo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4),
            new Arista(3, 5, 8)
        ));
        assert !verificarMST(grafo, conCiclo, V) : "Con ciclo debe ser inválido";
        System.out.println("Con ciclo: OK");

        // Disconexo (no conecta todos los vértices)
        List<Arista> disconexo = new ArrayList<>(Arrays.asList(
            new Arista(2, 5, 1), new Arista(0, 5, 2),
            new Arista(1, 5, 3), new Arista(0, 1, 4)
        ));
        assert !verificarMST(grafo, disconexo, V) : "Disconexo debe ser inválido";
        System.out.println("Disconexo: OK");

        System.out.println("✓ Ej06: Verificar MST OK");
    }
}
