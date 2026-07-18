/**
 * Ej11: Heap con redimensión automática (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Heap que se redimensiona automáticamente al igual que ArrayList.
 *
 * Estrategia:
 *   - Crecimiento: cuando tam == datos.length, duplicar el tamaño.
 *   - Reducción (opcional): cuando tam <= datos.length/4 y datos.length > CAP_INICIAL,
 *     reducir a la mitad. Esto evita oscilación de memoria (thrashing).
 *
 * Esto es necesario en aplicaciones donde no sabés la cantidad
 * de elementos de antemano.
 *
 * NOTA: El factor de carga 1/4 para reducción evita el "thrashing"
 * (crecer-reducir-crecer-reducir) cuando el heap oscila cerca del borde.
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
        asegurarCapacidad();
        datos[tam] = valor;
        siftUp(tam);
        tam++;
    }

    public T extractMin() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        T min = datos[0];
        tam--;
        datos[0] = datos[tam];
        datos[tam] = null;
        siftDown(0);
        reducirSiNecesario();
        return min;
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
        if (tam < datos.length) return;

        int nuevaCapacidad = datos.length * 2;
        T[] nuevo = (T[]) new Comparable[nuevaCapacidad];
        for (int i = 0; i < tam; i++) {
            nuevo[i] = datos[i];
        }
        datos = nuevo;
    }

    @SuppressWarnings("unchecked")
    private void reducirSiNecesario() {
        if (tam > datos.length / 4 || datos.length <= CAPACIDAD_INICIAL) return;

        int nuevaCapacidad = Math.max(datos.length / 2, CAPACIDAD_INICIAL);
        T[] nuevo = (T[]) new Comparable[nuevaCapacidad];
        for (int i = 0; i < tam; i++) {
            nuevo[i] = datos[i];
        }
        datos = nuevo;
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

        // Verificar capacidad inicial
        assert heap.capacidad() == CAPACIDAD_INICIAL
            : "Capacidad inicial: " + heap.capacidad();
        assert heap.isEmpty();
        assert heap.size() == 0;

        // Insertar muchos elementos (forzar redimensión múltiple)
        int total = 1000;
        for (int i = 1; i <= total; i++) {
            heap.insert(i);
        }

        assert heap.size() == total;
        assert heap.capacidad() >= total : "Debería haber redimensionado";

        // Verificar que el mínimo es 1
        assert heap.peek() == 1 : "Mínimo debería ser 1, es " + heap.peek();

        // Extraer todo y verificar orden ascendente
        int prev = Integer.MIN_VALUE;
        int count = 0;
        while (!heap.isEmpty()) {
            int val = heap.extractMin();
            assert val >= prev : "Fuera de orden: " + prev + " > " + val;
            prev = val;
            count++;
        }
        assert count == total : "Se extrajeron " + count + " de " + total;

        // Después de extraer, la capacidad debería haber reducido
        assert heap.capacidad() <= total : "Debería haber reducido: "
            + heap.capacidad() + " > " + total;
        assert heap.capacidad() >= CAPACIDAD_INICIAL;

        // Insertar después de vaciar
        heap.insert(100);
        assert heap.peek() == 100;
        assert heap.size() == 1;

        // Probar con String
        Ej11_HeapRedimensionable<String> strHeap = new Ej11_HeapRedimensionable<>();
        strHeap.insert("zorro");
        strHeap.insert("abeja");
        strHeap.insert("perro");
        assert strHeap.extractMin().equals("abeja");
        assert strHeap.extractMin().equals("perro");
        assert strHeap.extractMin().equals("zorro");
        assert strHeap.isEmpty();

        System.out.println("Ej11: Heap redimensionable SOLUCIÓN OK");
    }
}
