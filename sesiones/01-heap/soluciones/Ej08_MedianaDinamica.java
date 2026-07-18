/**
 * Ej08: Mediana dinámica con dos heaps (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Clase que recibe un flujo de números y puede devolver la mediana
 * en cualquier momento en O(1).
 *
 * Estrategia con dos heaps:
 *   - maxHeap (mitad inferior): guarda los números MÁS CHICOS
 *   - minHeap (mitad superior): guarda los números MÁS GRANDES
 *
 * Invariante crítico:
 *   maxHeap.size() == minHeap.size()   → cantidad par de elementos
 *   maxHeap.size() == minHeap.size() + 1 → cantidad impar
 *   NUNCA minHeap puede tener más elementos que maxHeap
 *
 * Al insertar:
 *   1. Si maxHeap está vacío o num <= maxHeap.peek(), va al maxHeap.
 *      Sino, va al minHeap.
 *   2. Balancear: si maxHeap tiene 2+ más que minHeap, pasar uno.
 *      Si minHeap tiene más que maxHeap, pasar uno a maxHeap.
 *
 * Mediana:
 *   - Si cantidad impar: maxHeap.peek()
 *   - Si cantidad par: (maxHeap.peek() + minHeap.peek()) / 2.0
 */
import java.util.PriorityQueue;
import java.util.Collections;

public class Ej08_MedianaDinamica {

    private PriorityQueue<Integer> maxHeap; // mitad inferior
    private PriorityQueue<Integer> minHeap; // mitad superior

    public Ej08_MedianaDinamica() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.add(num);
        } else {
            minHeap.add(num);
        }

        // Balancear
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.add(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.isEmpty()) {
            throw new IllegalStateException("No hay elementos");
        }
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
        return maxHeap.peek();
    }

    public static void main(String[] args) {
        // Caso normal
        Ej08_MedianaDinamica md = new Ej08_MedianaDinamica();
        md.addNum(1);
        assert md.findMedian() == 1.0 : "Mediana [1]";
        md.addNum(2);
        assert md.findMedian() == 1.5 : "Mediana [1,2]";
        md.addNum(3);
        assert md.findMedian() == 2.0 : "Mediana [1,2,3]";
        md.addNum(4);
        assert md.findMedian() == 2.5 : "Mediana [1,2,3,4]";
        md.addNum(5);
        assert md.findMedian() == 3.0 : "Mediana [1,2,3,4,5]";

        // Flujo creciente 1..10
        Ej08_MedianaDinamica md2 = new Ej08_MedianaDinamica();
        for (int i = 1; i <= 10; i++) md2.addNum(i);
        assert md2.findMedian() == 5.5 : "Mediana 1..10";

        // Flujo decreciente 10..1
        Ej08_MedianaDinamica md3 = new Ej08_MedianaDinamica();
        for (int i = 10; i >= 1; i--) md3.addNum(i);
        assert md3.findMedian() == 5.5 : "Mediana 10..1";

        // Alternados: grande, chico, grande, chico
        Ej08_MedianaDinamica md4 = new Ej08_MedianaDinamica();
        md4.addNum(10);
        md4.addNum(1);
        md4.addNum(9);
        md4.addNum(2);
        md4.addNum(8);
        md4.addNum(3);
        assert md4.findMedian() == 5.5 : "Mediana alternada";

        // Elementos repetidos
        Ej08_MedianaDinamica md5 = new Ej08_MedianaDinamica();
        md5.addNum(5);
        md5.addNum(5);
        md5.addNum(5);
        assert md5.findMedian() == 5.0 : "Mediana repetidos";
        md5.addNum(5);
        assert md5.findMedian() == 5.0;
        md5.addNum(5);
        assert md5.findMedian() == 5.0;

        // Un solo elemento
        Ej08_MedianaDinamica md6 = new Ej08_MedianaDinamica();
        md6.addNum(42);
        assert md6.findMedian() == 42.0;

        System.out.println("Ej08: Mediana dinámica SOLUCIÓN OK");
    }
}
