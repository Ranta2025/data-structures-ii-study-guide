/**
 * Ej01: Planificador de Tareas con Dependencias y Prioridades (⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - Grafo dirigido para dependencias (Kahn = orden topológico)
 *   - PriorityQueue para ordenar por prioridad (y duración como desempate)
 *   - Mapa de grado de entrada para detectar ciclos y saber qué tareas están listas
 *
 * Complejidad:
 *   - Construcción de estructuras: O(V+E)
 *   - Kahn: O(V+E)
 *   - Heap operations: O(V log V) en total
 *   - Total: O(V log V + E)
 *
 * Espacio: O(V+E)
 */
import java.util.*;

public class Sol01_PlanificadorTareas {

    static class Tarea {
        String id;
        int prioridad;
        int duracion;
        List<String> dependencias;

        public Tarea(String id, int prioridad, int duracion, List<String> dependencias) {
            this.id = id;
            this.prioridad = prioridad;
            this.duracion = duracion;
            this.dependencias = dependencias != null ? dependencias : new ArrayList<>();
        }
    }

    private Map<String, Tarea> tareas;

    public Sol01_PlanificadorTareas() {
        this.tareas = new HashMap<>();
    }

    public void cargarTareas(List<Tarea> lista) {
        for (Tarea t : lista) {
            tareas.put(t.id, t);
        }
    }

    public List<String> planificar() {
        // 1. Mapa de grado (dependencias pendientes)
        Map<String, Integer> grado = new HashMap<>();
        // 2. Grafo de dependencias: quienDependeDeMi -> lista de tareas que me esperan
        Map<String, List<String>> grafo = new HashMap<>();

        for (Tarea t : tareas.values()) {
            grado.put(t.id, t.dependencias.size());
            grafo.putIfAbsent(t.id, new ArrayList<>());
            for (String dep : t.dependencias) {
                grafo.putIfAbsent(dep, new ArrayList<>());
                grafo.get(dep).add(t.id);
            }
        }

        // 3. Heap: ordenado por prioridad DESC, duracion ASC
        PriorityQueue<Tarea> heap = new PriorityQueue<>((a, b) -> {
            if (b.prioridad != a.prioridad) return b.prioridad - a.prioridad;
            return a.duracion - b.duracion;
        });

        // 4. Cargar tareas sin dependencias
        for (Tarea t : tareas.values()) {
            if (grado.get(t.id) == 0) {
                heap.add(t);
            }
        }

        // 5. Procesar
        List<String> resultado = new ArrayList<>();
        int tiempoTotal = 0;

        while (!heap.isEmpty()) {
            Tarea t = heap.poll();
            resultado.add(t.id);
            tiempoTotal += t.duracion;

            for (String dependiente : grafo.get(t.id)) {
                int nuevoGrado = grado.get(dependiente) - 1;
                grado.put(dependiente, nuevoGrado);
                if (nuevoGrado == 0) {
                    heap.add(tareas.get(dependiente));
                }
            }
        }

        // 6. Verificar si hay ciclo
        if (resultado.size() < tareas.size()) {
            throw new IllegalStateException("Dependencia circular detectada");
        }

        System.out.println("Orden de procesamiento: " + resultado);
        System.out.println("Tiempo total estimado: " + tiempoTotal + " minutos");
        return resultado;
    }

    public static void main(String[] args) {
        List<Tarea> lista = Arrays.asList(
            new Tarea("A", 4, 30, Arrays.asList("C")),
            new Tarea("B", 5, 10, Arrays.asList("A")),
            new Tarea("C", 3, 20, new ArrayList<>()),
            new Tarea("D", 5, 15, new ArrayList<>())
        );

        Sol01_PlanificadorTareas p = new Sol01_PlanificadorTareas();
        p.cargarTareas(lista);
        List<String> orden = p.planificar();
        // Esperado: [C, D, A, B] o [D, C, A, B] (D y C tienen misma prioridad,
        // pero D tiene menor duración)
        System.out.println("Resultado: " + orden);

        // Test ciclo
        try {
            List<Tarea> conCiclo = Arrays.asList(
                new Tarea("X", 1, 5, Arrays.asList("Y")),
                new Tarea("Y", 1, 5, Arrays.asList("Z")),
                new Tarea("Z", 1, 5, Arrays.asList("X"))
            );
            Sol01_PlanificadorTareas p2 = new Sol01_PlanificadorTareas();
            p2.cargarTareas(conCiclo);
            p2.planificar();
            System.out.println("ERROR: debió detectar ciclo");
        } catch (IllegalStateException e) {
            System.out.println("Ciclo detectado correctamente: " + e.getMessage());
        }

        System.out.println("Sol01: Planificador de Tareas OK");
    }
}
