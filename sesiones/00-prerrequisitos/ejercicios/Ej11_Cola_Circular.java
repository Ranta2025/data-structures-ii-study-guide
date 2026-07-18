/**
 * Cola Circular con Arreglo (⭐⭐⭐)
 * 
 * Implementá una cola genérica usando un arreglo circular.
 * 
 | Operación | Comportamiento |
 |-----------|---------------|
 | enqueue(x) | Agrega al final, redimensiona si está llena |
 | dequeue() | Elimina del frente, lanza NoSuchElementException si vacía |
 | peek() | Devuelve el frente sin eliminar |
 | isEmpty() | true si tamano == 0 |
 | size() | Cantidad de elementos |
 * 
 * La redimensión debe preservar el orden FIFO.
 */
import java.util.NoSuchElementException;
import java.util.Arrays;

public class Ej11_Cola_Circular {
    // TODO: implementar ColaCircular<T>
    
    public static void main(String[] args) {
        ColaCircular<String> cola = new ColaCircular<>(3);  // capacidad inicial chica
        
        // Prueba básica
        cola.enqueue("A");
        cola.enqueue("B");
        cola.enqueue("C");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: A)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: B)");
        System.out.println("peek: " + cola.peek() + " (esperado: C)");
        
        // Probar el wrap-around (comportamiento circular)
        cola.enqueue("D");
        cola.enqueue("E");
        System.out.println("size: " + cola.size() + " (esperado: 3)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: C)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: D)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: E)");
        System.out.println("isEmpty: " + cola.isEmpty() + " (esperado: true)");
        
        // Probar redimensión (capacity 3, forzar crecimiento)
        ColaCircular<Integer> nums = new ColaCircular<>(2);
        for (int i = 1; i <= 10; i++) {
            nums.enqueue(i);
        }
        System.out.println("size después de 10 enqueues: " + nums.size() + " (esperado: 10)");
        for (int i = 1; i <= 10; i++) {
            int val = nums.dequeue();
            System.out.printf("  %d (esperado: %d) %s%n", val, i, val == i ? "✓" : "✗");
        }
        
        // Caso borde: vacía
        try {
            nums.dequeue();
            System.out.println("ERROR: debería haber lanzado excepción");
        } catch (NoSuchElementException e) {
            System.out.println("dequeue en vacía → NoSuchElementException ✓");
        }
    }
    
    // --- Clase para implementar ---
    static class ColaCircular<T> {
        private T[] elementos;
        private int frente, final_, tamano;
        
        @SuppressWarnings("unchecked")
        public ColaCircular(int capacidadInicial) {
            // TODO
        }
        
        // TODO: enqueue, dequeue, peek, isEmpty, size
        // TODO: redimensionar
    }
}
