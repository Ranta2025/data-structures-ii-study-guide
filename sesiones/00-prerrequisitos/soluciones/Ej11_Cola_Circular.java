/**
 * Cola Circular con Arreglo (⭐⭐⭐)
 * 
 * Una cola con arreglo LINEAL desperdicia espacio: después de n dequeue,
 * tenés n espacios libres al inicio que no podés usar.
 * La solución es un arreglo CIRCULAR: cuando llegamos al final, volvemos
 * al principio usando el módulo (%).
 * 
 * frente = posición del primer elemento
 * final_ = posición del último elemento
 * 
 * Al hacer enqueue: final_ = (final_ + 1) % capacidad
 * Al hacer dequeue: frente = (frente + 1) % capacidad
 * 
 * La redimensión copia los elementos en orden FIFO (importante!)
 */
import java.util.NoSuchElementException;

public class Ej11_Cola_Circular {
    
    static class ColaCircular<T> {
        private T[] elementos;
        private int frente;    // índice del primer elemento
        private int final_;    // índice del último elemento
        private int tamano;
        
        @SuppressWarnings("unchecked")
        public ColaCircular(int capacidadInicial) {
            if (capacidadInicial <= 0) {
                throw new IllegalArgumentException("Capacidad debe ser positiva");
            }
            elementos = (T[]) new Object[capacidadInicial];
            frente = 0;
            final_ = -1;  // cola vacía
            tamano = 0;
        }
        
        public ColaCircular() {
            this(10);
        }
        
        public void enqueue(T valor) {
            if (tamano == elementos.length) {
                redimensionar(elementos.length * 2);
            }
            // Avanzar final_ circularmente
            final_ = (final_ + 1) % elementos.length;
            elementos[final_] = valor;
            tamano++;
        }
        
        public T dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Cola vacía");
            }
            T valor = elementos[frente];
            elementos[frente] = null;  // evitar memory leak
            frente = (frente + 1) % elementos.length;
            tamano--;
            return valor;
        }
        
        public T peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Cola vacía");
            }
            return elementos[frente];
        }
        
        public boolean isEmpty() {
            return tamano == 0;
        }
        
        public int size() {
            return tamano;
        }
        
        @SuppressWarnings("unchecked")
        private void redimensionar(int nuevaCapacidad) {
            T[] nuevo = (T[]) new Object[nuevaCapacidad];
            // Copiar en orden FIFO empezando desde 'frente'
            for (int i = 0; i < tamano; i++) {
                nuevo[i] = elementos[(frente + i) % elementos.length];
            }
            elementos = nuevo;
            frente = 0;
            final_ = tamano - 1;
        }
    }
    
    public static void main(String[] args) {
        ColaCircular<String> cola = new ColaCircular<>(3);
        
        // Prueba básica
        cola.enqueue("A");
        cola.enqueue("B");
        cola.enqueue("C");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: A)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: B)");
        System.out.println("peek: " + cola.peek() + " (esperado: C)");
        
        // Probar el wrap-around
        cola.enqueue("D");
        cola.enqueue("E");
        System.out.println("size: " + cola.size() + " (esperado: 3)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: C)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: D)");
        System.out.println("dequeue: " + cola.dequeue() + " (esperado: E)");
        System.out.println("isEmpty: " + cola.isEmpty() + " (esperado: true)");
        
        // Probar redimensión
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
}
