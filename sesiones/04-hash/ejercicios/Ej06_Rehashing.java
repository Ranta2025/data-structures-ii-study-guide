/**
 * Ej06: Rehashing automático (⭐⭐⭐⭐)
 *
 * Partiendo de tu implementación de Ej02 (chaining) o Ej03 (linear probing),
 * agregá rehashing automático: cuando el factor de carga supere 0.75,
 * redimensioná la tabla al doble y reinsertá TODO.
 *
 * Métodos a implementar:
 *   - put(K clave, V valor): con rehashing automático si λ > 0.75
 *   - get(K clave): igual que antes
 *   - remove(K clave): igual que antes
 *   - getLoadFactor(): devuelve el factor de carga actual
 *
 * Pistas:
 *   - En put, después de insertar, verificar λ
 *   - rehash(): crear arreglo nuevo del doble, recalcular hash para cada elemento
 *   - Con chaining es más simple (no hay tombstones)
 *
 * CASOS BORDE:
 *   - Rehashing con tabla vacía (no hacer nada)
 *   - Rehashing cuando la tabla tiene 1 elemento
 *   - Insertar después de rehashing (debe usar la nueva capacidad)
 *   - Muchas inserciones seguidas (varios rehashes)
 */
public class Ej06_Rehashing<K, V> {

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
    private static final int CAPACIDAD_INICIAL = 4;  // chica para forzar rehash rápido
    private static final double FACTOR_CARGA_MAX = 0.75;

    @SuppressWarnings("unchecked")
    public Ej06_Rehashing() {
        // TODO
    }

    private int hash(K clave) {
        // TODO
        return 0;
    }

    public V put(K clave, V valor) {
        // TODO: insertar, verificar load factor, devolver valor anterior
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

    public double getLoadFactor() {
        // TODO
        return 0.0;
    }

    public int size() {
        // TODO
        return 0;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        // TODO: duplicar tamaño y reinsertar todo
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar que el rehashing ocurre automáticamente
        // Verificar load factor después de cada inserción
        // Verificar que los elementos siguen accesibles después del rehash
        System.out.println("Ej06: Rehashing automático");
    }
}
