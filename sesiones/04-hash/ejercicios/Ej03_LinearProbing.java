/**
 * Ej03: Tabla hash con Linear Probing (⭐⭐)
 *
 * Implementá una tabla hash genérica <K, V> usando direccionamiento abierto
 * con linear probing: (hash(k) + i) % tamaño
 *
 * Métodos a implementar:
 *   - put(K clave, V valor): inserta o actualiza
 *   - get(K clave): devuelve el valor o null
 *   - remove(K clave): elimina usando TOMBSTONE
 *   - size(): cantidad de elementos
 *   - isEmpty(): true si está vacía
 *
 * Pistas:
 *   - Necesitás un arreglo de Entradas (clave, valor, estáActiva)
 *   - En put: linear probe hasta encontrar hueco o tombstone
 *   - En get: linear probe, si encontrás null → detenete
 *   - En remove: linear probe, marcar como tombstone
 *
 * CASOS BORDE:
 *   - Tabla llena (no se puede insertar)
 *   - Tombstone en medio de la cadena de búsqueda
 *   - Clave no existente (recorrer hasta encontrar null)
 */
public class Ej03_LinearProbing<K, V> {

    private static class Entrada<K, V> {
        K clave;
        V valor;
        boolean activo;  // false = tombstone

        Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.activo = true;
        }
    }

    private Entrada<K, V>[] tabla;
    private int tamaño;
    private static final int CAPACIDAD_INICIAL = 16;

    @SuppressWarnings("unchecked")
    public Ej03_LinearProbing() {
        // TODO: inicializar
    }

    private int hash(K clave) {
        // TODO
        return 0;
    }

    public void put(K clave, V valor) {
        // TODO: linear probe
    }

    public V get(K clave) {
        // TODO: linear probe
        return null;
    }

    public V remove(K clave) {
        // TODO: linear probe + marcar tombstone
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
        // IMPORTANTE: probar que los tombstones no rompen búsquedas
        System.out.println("Ej03: Tabla hash con Linear Probing");
    }
}
