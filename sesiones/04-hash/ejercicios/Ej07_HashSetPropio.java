/**
 * Ej07: HashSet propio (⭐⭐⭐⭐)
 *
 * Implementá tu propio HashSet<T> usando internamente tu HashMap
 * (podés usar el de Ej02 o el de Ej06 con rehashing).
 *
 * Métodos a implementar:
 *   - add(T elemento): agrega, devuelve true si no existía
 *   - remove(T elemento): elimina, devuelve true si existía
 *   - contains(T elemento): true si existe
 *   - size(): cantidad de elementos
 *   - isEmpty(): true si está vacío
 *
 * Pistas:
 *   - Como en Java: HashSet<T> es un HashMap<T, Object> con valores dummy
 *   - Usá un Object constante como valor: PRESENT = new Object()
 *   - add() → map.put(e, PRESENT) == null  (si devuelve null, no existía)
 *
 * CASOS BORDE:
 *   - Agregar elemento duplicado (debe devolver false)
 *   - Eliminar elemento que no existe (debe devolver false)
 *   - contains() en conjunto vacío
 */
public class Ej07_HashSetPropio<T> {

    // TODO: usá uno de tus HashMap implementados atrás
    // Ej02_HashChaining<T, Object> map = new Ej02_HashChaining<>();

    private static final Object PRESENT = new Object();

    public Ej07_HashSetPropio() {
        // TODO
    }

    public boolean add(T elemento) {
        // TODO
        return true;
    }

    public boolean remove(T elemento) {
        // TODO
        return true;
    }

    public boolean contains(T elemento) {
        // TODO
        return false;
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
        // Verificar: add, add duplicado, contains, remove, size
        System.out.println("Ej07: HashSet propio");
    }
}
