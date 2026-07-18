/**
 * Ej04: Tabla hash con Quadratic Probing (⭐⭐⭐)
 *
 * Implementá una tabla hash genérica <K, V> usando direccionamiento abierto
 * con quadratic probing: (hash(k) + i²) % tamaño
 *
 * Métodos a implementar:
 *   - put(K clave, V valor): inserta o actualiza
 *   - get(K clave): devuelve el valor o null
 *   - remove(K clave): elimina usando TOMBSTONE
 *   - size(): cantidad de elementos
 *   - isEmpty(): true si está vacía
 *
 * Pistas:
 *   - Usá i² (i * i) en vez de i en la sonda
 *   - La capacidad debe ser PRIMO para garantizar que se revisan todas las casillas
 *   - Misma lógica de tombstones que en linear probing
 *
 * CASOS BORDE:
 *   - Asegurar que la tabla no es potencia de 2 (usar primo)
 *   - Si no se encuentra espacio después de muchas iteraciones, lanzar excepción
 *   - Clave no existente — cuándo detener la búsqueda
 */
public class Ej04_QuadraticProbing<K, V> {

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

    @SuppressWarnings("unchecked")
    public Ej04_QuadraticProbing(int capacidad) {
        // TODO: asegurar que capacidad es primo
    }

    private boolean esPrimo(int n) {
        // TODO
        return true;
    }

    private int siguientePrimo(int n) {
        // TODO
        return n;
    }

    private int hash(K clave) {
        // TODO
        return 0;
    }

    public void put(K clave, V valor) {
        // TODO: quadratic probe (hash + i²) % capacidad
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
        // Verificar que quadratic probing encuentra espacio incluso con colisiones
        System.out.println("Ej04: Tabla hash con Quadratic Probing");
    }
}
