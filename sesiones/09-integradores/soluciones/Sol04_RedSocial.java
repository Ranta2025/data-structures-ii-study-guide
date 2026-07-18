/**
 * Ej04: Análisis de Red Social (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - Grafo no dirigido con lista de adyacencia
 *   - DFS iterativo (Stack) para componentes conexas
 *   - BFS (Queue) para distancia mínima
 *   - Grado = tamaño de lista de adyacencia
 *   - Coloreo BFS para verificar bipartito
 *
 * Complejidad:
 *   - Componentes conexas: O(V+E)
 *   - Personas influyentes: O(V)
 *   - Distancia (BFS): O(V+E)
 *   - Es bipartita: O(V+E)
 *
 * Espacio: O(V+E)
 */
import java.util.*;

public class Sol04_RedSocial {

    private int V;
    private List<List<Integer>> grafo;
    private Map<String, Integer> nombreAIndex;
    private Map<Integer, String> indexANombre;

    public Sol04_RedSocial() {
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

    // (a) Componentes conexas
    public List<List<String>> componentesConexas() {
        boolean[] visited = new boolean[V];
        List<List<String>> componentes = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                List<String> componente = new ArrayList<>();
                Stack<Integer> stack = new Stack<>();
                stack.push(i);

                while (!stack.isEmpty()) {
                    int u = stack.pop();
                    if (visited[u]) continue;
                    visited[u] = true;
                    componente.add(indexANombre.get(u));
                    for (int v : grafo.get(u)) {
                        if (!visited[v]) {
                            stack.push(v);
                        }
                    }
                }
                componentes.add(componente);
            }
        }
        return componentes;
    }

    // (b) Personas influyentes (mayor grado)
    public List<String> personasInfluyentes() {
        int maxGrado = 0;
        for (int i = 0; i < V; i++) {
            maxGrado = Math.max(maxGrado, grafo.get(i).size());
        }
        List<String> influyentes = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (grafo.get(i).size() == maxGrado) {
                influyentes.add(indexANombre.get(i));
            }
        }
        return influyentes;
    }

    // (c) Distancia BFS
    public int distancia(String p1, String p2) {
        if (p1.equals(p2)) return 0;
        int s = nombreAIndex.get(p1);
        int t = nombreAIndex.get(p2);

        Queue<Integer> q = new LinkedList<>();
        int[] dist = new int[V];
        Arrays.fill(dist, -1);
        dist[s] = 0;
        q.add(s);

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : grafo.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    if (v == t) return dist[v];
                    q.add(v);
                }
            }
        }
        return -1;
    }

    // (d) ¿Es bipartita?
    public boolean esBipartita() {
        int[] color = new int[V];
        for (int i = 0; i < V; i++) {
            if (color[i] == 0) {
                color[i] = 1;
                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                while (!q.isEmpty()) {
                    int u = q.poll();
                    for (int v : grafo.get(u)) {
                        if (color[v] == 0) {
                            color[v] = -color[u];
                            q.add(v);
                        } else if (color[v] == color[u]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Sol04_RedSocial red = new Sol04_RedSocial();
        red.agregarPersona("Ana");
        red.agregarPersona("Bob");
        red.agregarPersona("Carlos");
        red.agregarPersona("Diana");
        red.agregarPersona("Eva");
        red.agregarPersona("Facundo");

        red.agregarAmistad("Ana", "Bob");
        red.agregarAmistad("Bob", "Carlos");
        red.agregarAmistad("Diana", "Eva");

        System.out.println("Componentes conexas: " + red.componentesConexas());
        System.out.println("Influyentes (mayor grado): " + red.personasInfluyentes());
        System.out.println("Distancia Ana-Carlos: " + red.distancia("Ana", "Carlos"));
        System.out.println("Distancia Ana-Diana: " + red.distancia("Ana", "Diana"));
        System.out.println("Es bipartita? " + red.esBipartita());

        System.out.println("Sol04: Red Social OK");
    }
}
