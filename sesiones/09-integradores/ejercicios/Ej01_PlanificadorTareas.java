/**
 * Ej01: Planificador de Tareas con Dependencias y Prioridades (⭐⭐⭐)
 *
 * Implementar un planificador de tareas donde cada tarea tiene:
 *   - id (String)
 *   - prioridad (int, 1-5, donde 5 es urgente)
 *   - duracion (int, minutos estimados)
 *   - dependencias (String[] ids de tareas que deben completarse antes)
 *
 * El sistema debe:
 *   1. Verificar que no haya dependencias circulares (Kahn / DFS)
 *   2. Ordenar las tareas respetando dependencias (orden topológico)
 *   3. Entre las tareas listas, procesar primero las de mayor prioridad (Heap)
 *   4. Si hay empate de prioridad, la de menor duración
 *   5. Mostrar el orden final y el tiempo total estimado
 *
 * Pistas:
 *   - Usá un grafo dirigido para dependencias
 *   - Kahn: contador de dependencias pendientes por tarea
 *   - PriorityQueue con Comparator personalizado para prioridad/duración
 *   - Cuando una tarea se completa, decrementar el contador de sus dependientes
 *
 * CASOS BORDE:
 *   - Lista vacía
 *   - Tarea con dependencia a sí misma (autociclo)
 *   - Ciclo entre varias tareas
 *   - Varias tareas sin dependencias con la misma prioridad
 *   - Tarea que no existe como dependencia
 */
import java.util.*;

public class Ej01_PlanificadorTareas {

    static class Tarea {
        String id;
        int prioridad;  // 1 (baja) a 5 (urgente)
        int duracion;   // minutos
        List<String> dependencias;

        public Tarea(String id, int prioridad, int duracion, List<String> dependencias) {
            this.id = id;
            this.prioridad = prioridad;
            this.duracion = duracion;
            this.dependencias = dependencias;
        }
    }

    private Map<String, Tarea> tareas;

    public Ej01_PlanificadorTareas() {
        this.tareas = new HashMap<>();
    }

    // Cargar una lista de tareas
    public void cargarTareas(List<Tarea> lista) {
        for (Tarea t : lista) {
            tareas.put(t.id, t);
        }
    }

    /**
     * Planificar orden de ejecución.
     * @return Lista de ids en orden de procesamiento
     * @throws IllegalStateException si hay dependencia circular
     */
    public List<String> planificar() {
        // TODO: implementar
        // 1. Construir grafo de dependencias
        // 2. Contar dependencias pendientes por tarea (grados de entrada)
        // 3. Meter en un heap las tareas con dependenciasPendientes == 0
        //    (el heap ordena por prioridad desc, duracion asc)
        // 4. Mientras haya tareas en el heap:
        //    a. Extraer la del tope
        //    b. Agregarla al resultado
        //    c. Para cada tarea que dependía de esta:
        //       - Decrementar su contador
        //       - Si llegó a 0, meterla en el heap
        // 5. Si el resultado tiene menos tareas que las cargadas -> hay ciclo
        return null;
    }

    public static void main(String[] args) {
        // TODO: probar con el ejemplo del enunciado
        System.out.println("Ej01: Planificador de Tareas");
    }
}
