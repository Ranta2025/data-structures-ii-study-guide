/**
 * Ej11: Cache LRU (Least Recently Used) (⭐⭐⭐⭐⭐)
 *
 * Implementá un cache con capacidad limitada que elimine el elemento
 * usado menos recientemente cuando alcanza el límite.
 *
 * Requisitos:
 *   - get(K clave): devuelve valor, mueve el elemento al frente
 *   - put(K clave, V valor): inserta o actualiza; si está lleno,
 *     elimina el menos reciente (el del final)
 *   - Ambas operaciones en O(1)
 *
 * Estructura:
 *   HashMap<K, Nodo> + lista doblemente enlazada
 *   - HashMap: clave → nodo de la lista
 *   - Lista doble: orden de uso. Frente = más reciente, Final = más viejo
 *
 * Pistas:
 *   - Nodo<K,V> con anterior y siguiente
 *   - Mantené cabeza y cola de la lista doble
 *   - get(): si existe, mover nodo al frente (eliminar de posición actual + insertar al frente)
 *   - put(): si existe → actualizar y mover al frente. Si no → crear, poner al frente.
 *            Si tamaño > capacidad, eliminar cola y su entrada en HashMap
 *
 * CASOS BORDE:
 *   - Capacidad 1
 *   - get() de clave que no existe → devolver null
 *   - put() con clave ya existente (actualizar y mover al frente)
 *   - put() después de que se eliminó el último por LRU
 */
public class Ej11_CacheLRU<K, V> {

    private static class Nodo<K, V> {
        K clave;
        V valor;
        Nodo<K, V> anterior;
        Nodo<K, V> siguiente;

        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private final int capacidad;
    private Nodo<K, V> cabeza;  // más reciente
    private Nodo<K, V> cola;    // más viejo
    private java.util.Map<K, Nodo<K, V>> mapa;

    public Ej11_CacheLRU(int capacidad) {
        // TODO
        this.capacidad = capacidad;
    }

    public V get(K clave) {
        // TODO: si existe, mover al frente y devolver valor
        return null;
    }

    public void put(K clave, V valor) {
        // TODO: insertar o actualizar; si lleno, eliminar el menos reciente
    }

    // ─── métodos auxiliares para la lista doble ───────────────────────────

    private void moverAlFrente(Nodo<K, V> nodo) {
        // TODO: sacar nodo de su posición actual y ponerlo al frente
    }

    private void agregarAlFrente(Nodo<K, V> nodo) {
        // TODO: agregar nodo al principio de la lista
    }

    private void eliminarNodo(Nodo<K, V> nodo) {
        // TODO: eliminar nodo de la lista doble
    }

    private Nodo<K, V> eliminarUltimo() {
        // TODO: eliminar y devolver el nodo de la cola
        return null;
    }

    public int size() {
        // TODO
        return 0;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar el cache LRU exhaustivamente
        // 1. Insertar hasta capacidad, verificar que los más viejos se eliminan
        // 2. get() de un elemento — debe moverlo al frente
        // 3. Actualizar un elemento existente
        // 4. get() de clave inexistente → null
        System.out.println("Ej11: Cache LRU");
    }
}
