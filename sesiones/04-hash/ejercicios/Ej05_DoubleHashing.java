/**
 * Ej05: Tabla hash con Double Hashing (⭐⭐⭐)
 *
 * Implementá una tabla hash genérica <K, V> usando direccionamiento abierto
 * con double hashing: (hash1(k) + i * hash2(k)) % tamaño
 *
 * hash1(k) = k.hashCode() % capacidad  (hash primario)
 * hash2(k) = primo_menor - (k.hashCode() % primo_menor)  (hash secundario, ≠ 0)
 *
 * Métodos a implementar:
 *   - put(K clave, V valor): inserta o actualiza
 *   - get(K clave): devuelve el valor o null
 *   - remove(K clave): elimina usando TOMBSTONE
 *   - size(): cantidad de elementos
 *   - isEmpty(): true si está vacía
 *
 * Pistas:
 *   - hash2 debe ser ≠ 0 siempre (si da 0, usar 1)
 *   - hash2 bien diseñado rompe el clustering secundario
 *   - Capacidad debe ser primo para mejor distribución
 *
 * CASOS BORDE:
 *   - hash2 que da 0 (forzar a 1)
 *   - Clave con hashCode negativo
 *   - Tabla casi llena
 */
public class Ej05_DoubleHashing<K, V> {

    private static class Entrada<K, V> {
        K clave;
        V valor;
        boolean activo;

        Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.activo = true;
        }
    }

    private Entrada<K, V>[] tabla;
    private int tamaño;
    private int capacidad;
    private static final int PRIMO_HASH2 = 7;  // primo para hash2

    @SuppressWarnings("unchecked")
    public Ej05_DoubleHashing(int capacidad) {
        // TODO
    }

    private int hash1(K clave) {
        // TODO: hash primario
        return 0;
    }

    private int hash2(K clave) {
        // TODO: hash secundario, debe devolver algo ≠ 0
        return 0;
    }

    public void put(K clave, V valor) {
        // TODO: (hash1 + i * hash2) % capacidad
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
        // Comparar distribución con linear y quadratic probing
        System.out.println("Ej05: Tabla hash con Double Hashing");
    }
}
