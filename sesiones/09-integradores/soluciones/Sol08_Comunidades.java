/**
 * Ej08: Detección de Comunidades en Red Social (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - DFS iterativo para componentes conexas (comunidades)
 *   - BFS con limitación de profundidad para sugerencias de amistad
 *   - Floyd-Warshall para calcular distancias entre todos los pares
 *   - Centralidad de cercanía: (V-1) / suma de distancias
 *
 * Complejidad:
 *   - Comunidades (DFS): O(V+E)
 *   - Sugerencias (BFS): O(V+E) por persona
 *   - Floyd-Warshall: O(V³)
 *   - Influencer (centralidad): O(V²)
 *
 * Espacio: O(V²) para matriz de Floyd-Warshall
 */
import java.util.*;

public class Sol08_Comunidades {

    private int V;
    private List<List<Integer>> grafo;
    private Map<String, Integer> nombreAIndex;
    private Map<Integer, String> indexANombre;

    public Sol08_Comunidades() {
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

    // (a) Comunidades (componentes conexas)
    public List<List<String>> encontrarComunidades() {
        boolean[] visited = new boolean[V];
        List<List<String>> comunidades = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                List<String> comunidad = new ArrayList<>();
                Stack<Integer> stack = new Stack<>();
                stack.push(i);
                while (!stack.isEmpty()) {
                    int u = stack.pop();
                    if (visited[u]) continue;
                    visited[u] = true;
                    comunidad.add(indexANombre.get(u));
                    for (int v : grafo.get(u)) {
                        if (!visited[v]) stack.push(v);
                    }
                }
                comunidades.add(comunidad);
            }
        }
        return comunidades;
    }

    // (b) Sugerir amigos (BFS profundidad 2)
    public List<String> sugerirAmigos(String persona) {
        if (!nombreAIndex.containsKey(persona)) return new ArrayList<>();

        int s = nombreAIndex.get(persona);
        int[] dist = new int[V];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new LinkedList<>();
        dist[s] = 0;
        q.add(s);

        while (!q.isEmpty()) {
            int u = q.poll();
            if (dist[u] >= 2) continue;
            for (int v : grafo.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }

        List<String> sugerencias = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (dist[i] == 2) {
                sugerencias.add(indexANombre.get(i));
            }
        }
        return sugerencias;
    }

    // (c) Influencer más central (Floyd-Warshall + cercanía)
    public String encontrarInfluencer() {
        int[][] dist = floydWarshall();
        int mejorNodo = -1;
        double mejorCentralidad = -1;

        for (int i = 0; i < V; i++) {
            int suma = 0;
            int alcanzables = 0;
            for (int j = 0; j < V; j++) {
                if (i != j && dist[i][j] < Integer.MAX_VALUE / 2) {
                    suma += dist[i][j];
                    alcanzables++;
                }
            }
            if (alcanzables > 0) {
                double centralidad = (double) (alcanzables * alcanzables) / suma;
                if (centralidad > mejorCentralidad) {
                    mejorCentralidad = centralidad;
                    mejorNodo = i;
                }
            }
        }
        return mejorNodo >= 0 ? indexANombre.get(mejorNodo) : null;
    }

    private int[][] floydWarshall() {
        int INF = Integer.MAX_VALUE / 2;
        int[][] dist = new int[V][V];
        for (int i = 0; i < V; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }
        for (int u = 0; u < V; u++) {
            for (int v : grafo.get(u)) {
                dist[u][v] = 1;
            }
        }
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        Sol08_Comunidades red = new Sol08_Comunidades();
        red.agregarPersona("Ana");
        red.agregarPersona("Bob");
        red.agregarPersona("Carlos");
        red.agregarPersona("Diana");
        red.agregarPersona("Eva");
        red.agregarPersona("Facundo");
        red.agregarPersona("Gabriela");

        // Comunidad 1: Ana, Bob, Carlos, Diana
        red.agregarAmistad("Ana", "Bob");
        red.agregarAmistad("Bob", "Carlos");
        red.agregarAmistad("Carlos", "Diana");
        red.agregarAmistad("Ana", "Carlos");

        // Comunidad 2: Eva, Facundo, Gabriela
        red.agregarAmistad("Eva", "Facundo");
        red.agregarAmistad("Facundo", "Gabriela");

        System.out.println("Comunidades: " + red.encontrarComunidades());
        System.out.println("Sugerencias para Ana: " + red.sugerirAmigos("Ana"));
        System.out.println("Influencer: " + red.encontrarInfluencer());

        System.out.println("Sol08: Detección de Comunidades OK");
    }
}
