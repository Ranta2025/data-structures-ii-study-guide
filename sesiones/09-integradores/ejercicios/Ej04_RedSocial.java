/**
 * Ej04: Análisis de Red Social (⭐⭐⭐⭐⭐)
 *
 * Dado un grafo NO DIRIGIDO que representa una red social:
 *   - Nodos = personas
 *   - Aristas = amistad
 *
 * Implementar:
 *   (a) Encontrar TODAS las componentes conexas (DFS)
 *   (b) Encontrar la(s) persona(s) más influyente(s) (mayor grado)
 *   (c) Distancia entre dos personas (BFS — mínimo número de amistades)
 *   (d) Recomendar "comunidades": para cada componente conexa,
 *       identificar las personas que podrían formar un subgrupo
 *       (bipartito: dividir en dos conjuntos según si son
 *        reachables con cantidad par/impar de aristas)
 *
 * Pistas:
 *   - DFS con visited[] para componentes conexas
 *   - BFS para distancia mínima (sin pesos, aristas = 1)
 *   - Grado = tamaño de la lista de adyacencia
 *   - Para bipartito: BFS coloreando con 2 colores
 *
 * CASOS BORDE:
 *   - Grafo vacío
 *   - Un solo nodo sin aristas
 *   - Todos conectados (una sola componente)
 *   - Dos personas sin conexión (distancia INF)
 *   - Grafo con miles de nodos (cuidado con recursión en DFS)
 */
import java.util.*;

public class Ej04_RedSocial {

    private int V;
    private List<List<Integer>> grafo;
    private Map<String, Integer> nombreAIndex;
    private Map<Integer, String> indexANombre;

    public Ej04_RedSocial() {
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

    // (a) Encontrar componentes conexas
    public List<List<String>> componentesConexas() {
        // TODO: DFS iterativo para evitar desbordamiento de pila
        // visited[] booleano
        // Para cada nodo no visitado, iniciar DFS y recolectar todos los alcanzables
        return null;
    }

    // (b) Personas más influyentes (mayor grado)
    public List<String> personasInfluyentes() {
        // TODO: encontrar el grado máximo y devolver todas las personas con ese grado
        return null;
    }

    // (c) Distancia mínima entre dos personas (BFS)
    public int distancia(String p1, String p2) {
        // TODO: BFS estándar, devolver -1 si no hay camino
        return -1;
    }

    // (d) ¿La red es bipartita? (se puede dividir en 2 grupos)
    public boolean esBipartita() {
        // TODO: BFS con colores (0 = no coloreado, 1 = rojo, -1 = azul)
        // Para cada componente conexa:
        //   color[inicio] = 1
        //   BFS: si vecino no coloreado, color opuesto; si coloreado igual -> no bipartito
        return true;
    }

    public static void main(String[] args) {
        // TODO: crear red social de ejemplo, probar todas las funciones
        System.out.println("Ej04: Análisis de Red Social");
    }
}
