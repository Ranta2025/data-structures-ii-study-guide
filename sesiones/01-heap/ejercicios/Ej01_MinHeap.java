/**
 * Ej01: MinHeap desde cero (⭐)
 *
 * Implementá un MinHeap (montículo de mínimos) usando un arreglo.
 * Cada nodo debe cumplir: padre <= hijos
 *
 * Métodos a implementar:
 *   - insert(int valor): agrega un elemento y restaura la propiedad con sift-up
 *   - extractMin(): elimina y devuelve el mínimo (raíz), restaura con sift-down
 *   - peek(): devuelve el mínimo sin eliminarlo
 *   - isEmpty(): true si el heap está vacío
 *   - size(): cantidad de elementos
 *
 * Pistas:
 *   - Usá sift-up después de insertar
 *   - Usá sift-down después de extraer
 *   - Fórmulas 0-based: padre(i) = (i-1)/2, hijoIzq(i) = 2*i+1, hijoDer(i) = 2*i+2
 *
 * CASOS BORDE a considerar:
 *   - Insertar en heap vacío
 *   - Extraer de heap con un solo elemento
 *   - Extraer de heap vacío (lanzar excepción)
 *   - Sift-down cuando solo existe hijo izquierdo
 */
public class Ej01_MinHeap {

    private int[] datos;
    private int tam;

    public Ej01_MinHeap(int capacidad) {
        // TODO: inicializar el arreglo con la capacidad dada
    }

    public void insert(int valor) {
        // TODO: agregar al final y hacer sift-up
    }

    public int extractMin() {
        // TODO: guardar raíz, poner último en raíz, reducir tamaño, sift-down, devolver
        return 0;
    }

    public int peek() {
        // TODO: devolver raíz sin modificar
        return 0;
    }

    public boolean isEmpty() {
        // TODO
        return true;
    }

    public int size() {
        // TODO
        return 0;
    }

    // ─── métodos auxiliares ───────────────────────────────────────────────

    private void siftUp(int i) {
        // TODO: mientras i > 0 y datos[i] < datos[padre], intercambiar y subir
    }

    private void siftDown(int i) {
        // TODO: mientras datos[i] > algún hijo, intercambiar con el menor hijo
        // CUIDADO: el hijo derecho puede no existir (der >= tam)
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar insert, extractMin, peek, casos borde
        System.out.println("Ej01: MinHeap desde cero");
    }
}
