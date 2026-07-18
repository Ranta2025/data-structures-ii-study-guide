/**
 * Ej02: Heap genérico <T extends Comparable<T>> (⭐⭐) — SOLUCIÓN
 *
 * Versión genérica de MinHeap que funciona con cualquier tipo
 * que implemente Comparable.
 *
 * Sutiliza: en Java no se puede crear new T[capacidad], pero sí
 * (T[]) new Comparable[capacidad] porque T extends Comparable<T>.
 */
public class Ej02_HeapGenerico<T extends Comparable<T>> {

    private T[] datos;
    private int tam;

    @SuppressWarnings("unchecked")
    public Ej02_HeapGenerico(int capacidad) {
        datos = (T[]) new Comparable[capacidad];
        tam = 0;
    }

    public void insert(T valor) {
        if (valor == null) {
            throw new NullPointerException("No se permiten nulls en el heap");
        }
        if (tam == datos.length) {
            throw new IllegalStateException("Heap lleno");
        }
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
        datos[tam] = null; // evitar memory leak
        siftDown(0);
        return min;
    }

    public T peek() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        return datos[0];
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public int size() {
        return tam;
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
        // Prueba con Integer
        Ej02_HeapGenerico<Integer> heapInt = new Ej02_HeapGenerico<>(10);
        heapInt.insert(5);
        heapInt.insert(1);
        heapInt.insert(3);
        assert heapInt.extractMin() == 1;
        assert heapInt.extractMin() == 3;
        assert heapInt.extractMin() == 5;

        // Prueba con String
        Ej02_HeapGenerico<String> heapStr = new Ej02_HeapGenerico<>(10);
        heapStr.insert("perro");
        heapStr.insert("gato");
        heapStr.insert("abeja");
        assert heapStr.extractMin().equals("abeja");
        assert heapStr.extractMin().equals("gato");
        assert heapStr.extractMin().equals("perro");

        // Prueba null
        try {
            heapInt.insert(null);
            assert false : "Debió lanzar NullPointerException";
        } catch (NullPointerException e) {
            // OK
        }

        // Prueba con Double
        Ej02_HeapGenerico<Double> heapDbl = new Ej02_HeapGenerico<>(5);
        heapDbl.insert(3.14);
        heapDbl.insert(2.71);
        heapDbl.insert(1.41);
        assert heapDbl.extractMin() == 1.41;
        assert heapDbl.extractMin() == 2.71;
        assert heapDbl.extractMin() == 3.14;

        System.out.println("Ej02: Heap genérico SOLUCIÓN OK");
    }
}
