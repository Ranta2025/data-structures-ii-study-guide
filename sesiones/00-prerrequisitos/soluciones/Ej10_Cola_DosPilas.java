/**
 * Cola con Dos Pilas (⭐⭐⭐)
 * 
 * Estrategia: 
 * - enqueue: siempre a la pila de entrada
 * - dequeue: si la pila de salida está vacía, volcamos entrada → salida
 * 
 * ¿Por qué funciona?
 * Al volcar entrada → salida, invertimos el orden dos veces.
 * Entrada: [1, 2, 3] (1 es el más viejo)
 * Salida (después de volcar): [3, 2, 1] (1 es el tope → FIFO!)
 * 
 * Complejidad:
 * - enqueue: O(1)
 * - dequeue: O(1) amortizado (cada elemento se mueve UNA vez)
 *   Si hay n elementos, los n dequeue juntos cuestan ~2n operaciones → O(1) cada uno
 */
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

public class Ej10_Cola_DosPilas {
    
    static class ColaConDosPilas<T> {
        // Usamos Deque como pila (push/pop en el frente)
        private Deque<T> pilaEntrada = new ArrayDeque<>();
        private Deque<T> pilaSalida = new ArrayDeque<>();
        
        public void enqueue(T valor) {
            pilaEntrada.push(valor);
        }
        
        public T dequeue() {
            // Si la pila de salida está vacía, volcamos entrada → salida
            if (pilaSalida.isEmpty()) {
                while (!pilaEntrada.isEmpty()) {
                    pilaSalida.push(pilaEntrada.pop());
                }
            }
            if (pilaSalida.isEmpty()) {
                throw new NoSuchElementException("Cola vacía");
            }
            return pilaSalida.pop();
        }
        
        public T peek() {
            if (pilaSalida.isEmpty()) {
                while (!pilaEntrada.isEmpty()) {
                    pilaSalida.push(pilaEntrada.pop());
                }
            }
            if (pilaSalida.isEmpty()) {
                throw new NoSuchElementException("Cola vacía");
            }
            return pilaSalida.peek();
        }
        
        public boolean isEmpty() {
            return pilaEntrada.isEmpty() && pilaSalida.isEmpty();
        }
        
        public int size() {
            return pilaEntrada.size() + pilaSalida.size();
        }
    }
    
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
}
