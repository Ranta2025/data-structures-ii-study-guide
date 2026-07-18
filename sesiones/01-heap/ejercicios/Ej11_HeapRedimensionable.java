/**
 * Ej11: Heap con redimensión automática (⭐⭐⭐⭐⭐)
 *
 * Implementá un heap que se redimensione automáticamente
 * cuando se llena, similar a ArrayList.
 *
 * Estrategia de redimensión:
 *   - Cuando el arreglo está lleno (tam == datos.length),
 *     crear un nuevo arreglo del DOBLE de tamaño y copiar.
 *   - Podés también reducir el tamaño cuando esté muy vacío
 *     (opcional: cuando tam <= datos.length/4, reducir a la mitad).
 *
 * Esto es importante en aplicaciones donde no sabés
 * de antemano cuántos elementos vas a tener.
 *
 * CASOS BORDE:
 *   - Muchas inserciones seguidas (probá con 1000+)
 *   - Insertar después de varias extracciones
 *   - Heap vacío después de muchas extracciones
 *   - Redimensionar cuando hay 0 elementos (no dividir por 0)
 */
public class Ej11_HeapRedimensionable<T extends Comparable<T>> {

    private T[] datos;
    private int tam;
    private static final int CAPACIDAD_INICIAL = 4;

    @SuppressWarnings("unchecked")
    public Ej11_HeapRedimensionable() {
        datos = (T[]) new Comparable[CAPACIDAD_INICIAL];
        tam = 0;
    }

    public void insert(T valor) {
        // TODO: si está lleno, redimensionar al doble
        // insertar al final, sift-up
    }

    public T extractMin() {
        // TODO: extraer raíz, sift-down
        // Opcional: si tam <= datos.length/4 y datos.length > CAPACIDAD_INICIAL,
        // reducir a la mitad
        return null;
    }

    public T peek() {
        if (tam == 0) return null;
        return datos[0];
    }

    public int size() {
        return tam;
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int capacidad() {
        return datos.length;
    }

    // ─── Redimensión ─────────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private void asegurarCapacidad() {
        // TODO: si tam == datos.length, crear nuevo arreglo del doble y copiar
    }

    @SuppressWarnings("unchecked")
    private void reducirSiNecesario() {
        // TODO: si tam <= datos.length/4 y datos.length > CAPACIDAD_INICIAL,
        // reducir a la mitad
    }

    private void siftUp(int i) {
        while (i > 0 && datos[i].compareTo(datos[(i - 1) / 2]) < 0) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int menor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            if (izq < tam && datos[izq].compareTo(datos[menor]) < 0) menor = izq;
            if (der < tam && datos[der].compareTo(datos[menor]) < 0) menor = der;
            if (menor == i) break;
            swap(i, menor);
            i = menor;
        }
    }

    private void swap(int i, int j) {
        T tmp = datos[i];
        datos[i] = datos[j];
        datos[j] = tmp;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        Ej11_HeapRedimensionable<Integer> heap = new Ej11_HeapRedimensionable<>();

        assert heap.capacidad() == 4 : "Capacidad inicial debería ser 4";

        // Insertar más de la capacidad inicial (forzar redimensión)
        for (int i = 1; i <= 100; i++) {
            heap.insert(i);
        }
        assert heap.size() == 100;
        assert heap.capacidad() >= 100 : "Debería haber redimensionado";

        // Verificar que el heap sigue funcionando
        assert heap.peek() == 1 : "Mínimo debería ser 1";

        // Extraer todo y verificar orden
        int prev = Integer.MIN_VALUE;
        while (!heap.isEmpty()) {
            int val = heap.extractMin();
            assert val >= prev : "Extracción fuera de orden: " + prev + " > " + val;
            prev = val;
        }
        // Después de extraer todo, la capacidad debería haber reducido
        assert heap.capacidad() <= 100 : "Debería haber reducido capacidad";

        // Probar heap vacío
        assert heap.peek() == null;
        assert heap.isEmpty();

        System.out.println("Ej11: Heap redimensionable OK");
    }
}
