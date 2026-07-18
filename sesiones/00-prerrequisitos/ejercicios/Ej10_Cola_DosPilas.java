/**
 * Cola con Dos Pilas (⭐⭐⭐)
 * 
 * Implementá una cola usando exclusivamente dos pilas (Deque<T>).
 * 
 * Estrategia:
 * - enqueue(x) → push a la pila de entrada
 * - dequeue() → si la pila de salida está vacía, pasá todo de entrada a salida
 *               (pop de entrada → push a salida), después pop de salida
 * 
 * Esto da O(1) amortizado para dequeue (cada elemento se mueve una sola vez).
 * 
 * Implementá: enqueue, dequeue, peek, isEmpty, size.
 * CASO BORDE: dequeue en cola vacía → NoSuchElementException
 */
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

public class Ej10_Cola_DosPilas {
    // TODO: implementar ColaConDosPilas<T>
    
    public static void main(String[] args) {
        ColaConDosPilas<Integer> cola = new ColaConDosPilas<>();
        
        // Prueba básica FIFO
        cola.enqueue(1);
        cola.enqueue(2);
        cola.enqueue(3);
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: 1)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: 2)");
        System.out.println("peek: " + cola.peek() + " (esperado: 3)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: 3)");
        System.out.println("isEmpty: " + cola.isEmpty() + " (esperado: true)");
        
        // Alternar enqueue y dequeue
        cola.enqueue(10);
        System.out.println("peek: " + cola.peek() + " (esperado: 10)");
        cola.enqueue(20);
        System.out.println("size: " + cola.size() + " (esperado: 2)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: 10)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: 20)");
        
        // Caso borde: cola vacía
        try {
            cola.dequeue();
            System.out.println("ERROR: debería haber lanzado excepción");
        } catch (NoSuchElementException e) {
            System.out.println("dequeue en vacía → NoSuchElementException ✓");
        }
    }
    
    // --- Clase para implementar ---
    static class ColaConDosPilas<T> {
        // TODO: dos Deque<T> como pilas
        // TODO: implementar métodos
    }
}
