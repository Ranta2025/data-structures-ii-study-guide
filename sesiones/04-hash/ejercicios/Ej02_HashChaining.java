/**
 * Ej02: Tabla hash con encadenamiento (Separate Chaining) (⭐⭐)
 *
 * Implementá una tabla hash genérica <K, V> que use listas enlazadas
 * para manejar colisiones.
 *
 * Métodos a implementar:
 *   - put(K clave, V valor): inserta o actualiza
 *   - get(K clave): devuelve el valor o null si no existe
 *   - remove(K clave): elimina y devuelve el valor, o null
 *   - size(): cantidad de elementos
 *   - isEmpty(): true si está vacía
 *
 * Pistas:
 *   - Usá un arreglo de Nodos (lista enlazada simple)
 *   - put: buscar en la lista; si existe → actualizar; si no → insertar al frente
 *   - get: calcular hash, recorrer la lista, comparar con equals()
 *   - remove: buscar el nodo, mantener referencia al anterior, desenlazar
 *
 * CASOS BORDE:
 *   - Insertar clave que ya existe (actualizar valor)
 *   - Eliminar clave que no existe
 *   - Eliminar el primer nodo de la lista
 *   - Clave null (no soportado en esta implementación)
 */
public class Ej02_HashChaining<K, V> {

    private static class Nodo<K, V> {
        K clave;
        V valor;
        Nodo<K, V> siguiente;

        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Nodo<K, V>[] buckets;
    private int tamaño;
    private static final int CAPACIDAD_INICIAL = 16;

    @SuppressWarnings("unchecked")
    public Ej02_HashChaining() {
        // TODO: inicializar buckets
    }

    private int hash(K clave) {
        // TODO: devolver índice usando hashCode de la clave
        return 0;
    }

    public V put(K clave, V valor) {
        // TODO: devolver valor anterior o null si es nuevo
        return null;
    }

    public V get(K clave) {
        // TODO
        return null;
    }

    public V remove(K clave) {
        // TODO
        return null;
    }

    public int size() {
        // TODO
        return 0;
    }

    public boolean isEmpty() {
        // TODO
        return true;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar todas las operaciones
        // Casos: insertar, actualizar, buscar, eliminar, casos borde
        System.out.println("Ej02: Tabla hash con encadenamiento");
    }
}
