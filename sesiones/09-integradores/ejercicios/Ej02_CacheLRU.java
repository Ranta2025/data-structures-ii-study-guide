/**
 * Ej02: Cache LRU con Estadísticas (⭐⭐⭐⭐)
 *
 * Implementar un caché LRU (Least Recently Used) que:
 *   - Almacene pares clave-valor (String, String)
 *   - Tenga una capacidad máxima fija
 *   - Cuando se accede a una clave, se mueve al frente (recientemente usado)
 *   - Cuando se inserta y está lleno, se elimina el menos recientemente usado
 *
 * Además debe exportar estadísticas:
 *   - hits: cantidad de accesos exitosos
 *   - misses: cantidad de accesos fallidos
 *   - ratio: hits / (hits + misses)
 *   - topK(k): las k keys más accedidas (usar min-heap de tamaño k)
 *
 * Pistas:
 *   - HashMap<String, Nodo> para búsqueda O(1)
 *   - Lista doblemente enlazada para orden LRU
 *   - Contador de accesos por clave para estadísticas
 *   - Min-heap para top k (mantener los k elementos con más accesos)
 *
 * CASOS BORDE:
 *   - Capacidad 0 o negativa
 *   - Acceder a clave que no existe
 *   - Insertar clave que ya existe (actualizar valor y mover al frente)
 *   - Cache con un solo elemento
 *   - topK con k mayor a la cantidad de claves
 */
import java.util.*;

public class Ej02_CacheLRU {

    private class Nodo {
        String key, value;
        int accesos;     // contador de accesos
        Nodo prev, next;

        Nodo(String key, String value) {
            this.key = key;
            this.value = value;
            this.accesos = 0;
        }
    }

    private int capacidad;
    private Map<String, Nodo> mapa;
    private Nodo head, tail;  // centinelas de lista doblemente enlazada
    private int hits, misses;

    public Ej02_CacheLRU(int capacidad) {
        // TODO: inicializar
        this.capacidad = capacidad;
        this.mapa = new HashMap<>();
        this.head = new Nodo("", "");
        this.tail = new Nodo("", "");
        head.next = tail;
        tail.prev = head;
        this.hits = 0;
        this.misses = 0;
    }

    // Obtener valor por clave (actualiza LRU y contador de accesos)
    public String get(String key) {
        // TODO: implementar
        // Si existe: hits++, mover al frente, incrementar accesos, devolver value
        // Si no existe: misses++, devolver null
        return null;
    }

    // Insertar o actualizar clave-valor
    public void put(String key, String value) {
        // TODO: implementar
        // Si existe: actualizar value, mover al frente
        // Si no existe: crear nodo, insertar al frente
        //   Si está lleno: eliminar el último (tail.prev) del mapa y de la lista
    }

    // Ratio de aciertos
    public double hitRatio() {
        // TODO
        return 0.0;
    }

    // Obtener las k claves más accedidas
    public List<String> topK(int k) {
        // TODO: usar min-heap de tamaño k
        // La métrica es el contador de accesos
        return null;
    }

    // Mover un nodo al frente (más recientemente usado)
    private void moverAlFrente(Nodo nodo) {
        // TODO: desenganchar de su posición actual y ponerlo después de head
    }

    // Insertar un nodo después del head
    private void insertarAlFrente(Nodo nodo) {
        // TODO
    }

    // Eliminar un nodo de la lista
    private void eliminar(Nodo nodo) {
        // TODO
    }

    public static void main(String[] args) {
        // TODO: probar get, put, LRU, estadísticas, topK
        System.out.println("Ej02: Cache LRU con Estadísticas");
    }
}
