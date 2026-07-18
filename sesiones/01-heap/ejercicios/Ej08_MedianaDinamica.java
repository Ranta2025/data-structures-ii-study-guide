/**
 * Ej08: Mediana dinámica con dos heaps (⭐⭐⭐⭐)
 *
 * Implementá una clase que reciba un flujo de números y
 * pueda devolver la mediana en cualquier momento en O(1).
 *
 * Estrategia con dos heaps:
 *   - maxHeap (mitad inferior): contiene los números más chicos
 *   - minHeap (mitad superior): contiene los números más grandes
 *
 * Invariante: maxHeap.size() == minHeap.size() o maxHeap.size() == minHeap.size() + 1
 *
 * Al insertar:
 *   1. Si el número es <= tope del maxHeap (o maxHeap vacío), va al maxHeap
 *   2. Si no, va al minHeap
 *   3. Balancear los tamaños
 *
 * Al consultar mediana:
 *   - Si cantidad impar: raíz del maxHeap
 *   - Si cantidad par: promedio de ambas raíces
 *
 * CASOS BORDE:
 *   - Un solo elemento insertado
 *   - Dos elementos iguales
 *   - Flujo creciente
 *   - Flujo decreciente
 *   - Alternados: grande, chico, grande, chico
 */
import java.util.PriorityQueue;
import java.util.Collections;

public class Ej08_MedianaDinamica {

    // TODO: declarar maxHeap y minHeap

    public Ej08_MedianaDinamica() {
        // TODO: inicializar ambos heaps
    }

    public void addNum(int num) {
        // TODO: insertar manteniendo el invariante de tamaños
    }

    public double findMedian() {
        // TODO: devolver la mediana
        return 0.0;
    }

    public static void main(String[] args) {
        Ej08_MedianaDinamica md = new Ej08_MedianaDinamica();

        md.addNum(1);
        assert md.findMedian() == 1.0 : "Mediana con 1 elemento";

        md.addNum(2);
        assert md.findMedian() == 1.5 : "Mediana con 2 elementos";

        md.addNum(3);
        assert md.findMedian() == 2.0 : "Mediana con 3 elementos";

        // Probar flujo creciente
        Ej08_MedianaDinamica md2 = new Ej08_MedianaDinamica();
        for (int i = 1; i <= 10; i++) md2.addNum(i);
        assert md2.findMedian() == 5.5 : "Mediana 1..10";

        // Probar flujo decreciente
        Ej08_MedianaDinamica md3 = new Ej08_MedianaDinamica();
        for (int i = 10; i >= 1; i--) md3.addNum(i);
        assert md3.findMedian() == 5.5 : "Mediana 10..1";

        System.out.println("Ej08: Mediana dinámica OK");
    }
}
