/**
 * Ej08: Detección de Comunidades en Red Social (⭐⭐⭐⭐)
 *
 * Dado un grafo NO DIRIGIDO que representa una red social:
 *
 *   (a) Encontrar las comunidades (componentes conexas con DFS)
 *   (b) Sugerir amigos para cada persona (BFS hasta profundidad 2,
 *       excluyendo amigos directos y a sí mismo)
 *   (c) Determinar el "influencer" más central
 *       (Floyd-Warshall para encontrar quién minimiza la suma de distancias
 *        a todos los demás = centralidad de cercanía)
 *
 * Pistas:
 *   - DFS iterativo para componentes conexas
 *   - BFS limitado a profundidad 2 para sugerencias
 *   - Floyd-Warshall O(V³) para distancias entre todos los pares
 *   - Centralidad = (V-1) / suma de distancias a los demás
 *
 * CASOS BORDE:
 *   - Grafo vacío
 *   - Un solo nodo (no hay sugerencias, no hay centralidad)
 *   - Nodos aislados (distancia INF en Floyd)
 *   - Sugerencias cuando no hay amigos de amigos
 *   - Todos conectados a todos
 */
import java.util.*;

public class Ej08_Comunidades {

    private int V;
    private List<List<Integer>> grafo;
    private Map<String, Integer> nombreAIndex;
    private Map<Integer, String> indexANombre;

    public Ej08_Comunidades() {
        this.V = 0;
        this.grafo = new ArrayList<>();
        this.nombreAIndex = new HashMap<>();
        this.indexANombre = new HashMap<>();
    }

    public void agregarPersona(String nombre) {
        if (!nombreAIndex.containsKey(nombre)) {
            nombreAIndex.put(nombre, V);
            indexANombre.put(V, nombre);
            grafo.add(new ArrayList<>());
            V++;
        }
    }

    public void agregarAmistad(String p1, String p2) {
        int i1 = nombreAIndex.get(p1);
        int i2 = nombreAIndex.get(p2);
        grafo.get(i1).add(i2);
        grafo.get(i2).add(i1);
    }

    // (a) Comunidades = componentes conexas
    public List<List<String>> encontrarComunidades() {
        // TODO: DFS iterativo
        return null;
    }

    // (b) Sugerir amigos: BFS hasta profundidad 2, excluir amigos directos y sí mismo
    public List<String> sugerirAmigos(String persona) {
        // TODO: 1. BFS con distancia
        // 2. Si distancia == 2 y no es la misma persona, es sugerencia
        // 3. Excluir amigos directos (distancia == 1)
        return null;
    }

    // (c) Encontrar el influencer más central (menor suma de distancias a todos)
    public String encontrarInfluencer() {
        // TODO: 1. Floyd-Warshall para distancias entre todos los pares
        // 2. Para cada nodo, sumar distancias a los demás (ignorar INF)
        // 3. El que tiene menor suma es el más central
        return null;
    }

    // Floyd-Warshall
    private int[][] floydWarshall() {
        // TODO: matriz de distancias, INF si no hay conexión directa
        // Inicializar con pesos de aristas (1 para cada amistad)
        // Triple loop: k, i, j
        return null;
    }

    public static void main(String[] args) {
        // TODO: crear red social de ejemplo, probar comunidades, sugerencias, influencer
        System.out.println("Ej08: Detección de Comunidades");
    }
}
