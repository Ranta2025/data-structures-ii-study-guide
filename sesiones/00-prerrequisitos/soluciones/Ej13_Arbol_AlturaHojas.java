/**
 * Altura, Hojas y Espejo de Árbol Binario (⭐⭐)
 * 
 * - altura: max(altura(izq), altura(der)) + 1
 *   Árbol vacío → -1 (por convención, así raíz sola tiene altura 0)
 * - contarHojas: si no tiene hijos → 1; si no → contarHojas(izq) + contarHojas(der)
 * - espejo: nuevo árbol con izquierdo y derecho intercambiados recursivamente
 * - esArbolCompleto: todos los niveles llenos excepto el último (que se llena izq→der)
 * 
 * La clave de todos estos métodos es pensar recursivamente:
 * "Si ya sé la altura de mis subárboles, mi altura es..."
 */
import java.util.*;

public class Ej13_Arbol_AlturaHojas {
    
    static class ArbolBinario {
        Nodo raiz;
        
        static class Nodo {
            int valor;
            Nodo izquierdo, derecho;
            Nodo(int valor) { this.valor = valor; }
        }
        
        // --- Recorridos ---
        List<Integer> inOrder() {
            List<Integer> res = new ArrayList<>();
            inOrder(raiz, res);
            return res;
        }
        private void inOrder(Nodo n, List<Integer> res) {
            if (n == null) return;
            inOrder(n.izquierdo, res);
            res.add(n.valor);
            inOrder(n.derecho, res);
        }
        
        // --- Altura ---
        // Altura de nodo vacío = -1, de hoja = 0
        // La altura de un nodo es 1 + max(altura(izq), altura(der))
        public int altura() {
            return altura(raiz);
        }
        private int altura(Nodo n) {
            if (n == null) return -1;  // árbol vacío → -1
            return 1 + Math.max(altura(n.izquierdo), altura(n.derecho));
        }
        
        // --- Contar hojas ---
        // Hoja = nodo sin hijos
        public int contarHojas() {
            return contarHojas(raiz);
        }
        private int contarHojas(Nodo n) {
            if (n == null) return 0;
            if (n.izquierdo == null && n.derecho == null) return 1;
            return contarHojas(n.izquierdo) + contarHojas(n.derecho);
        }
        
        // --- Espejo ---
        // Crea un NUEVO árbol con izquierdo/derecho intercambiados
        public ArbolBinario espejo() {
            ArbolBinario nuevo = new ArbolBinario();
            nuevo.raiz = espejo(raiz);
            return nuevo;
        }
        private Nodo espejo(Nodo n) {
            if (n == null) return null;
            Nodo nuevo = new Nodo(n.valor);
            nuevo.izquierdo = espejo(n.derecho);   // izquierdo ← derecho original
            nuevo.derecho = espejo(n.izquierdo);   // derecho ← izquierdo original
            return nuevo;
        }
        
        // --- Es árbol completo? ---
        // Un árbol binario es COMPLETO si todos los niveles están llenos
        // excepto quizás el último, que se llena de izquierda a derecha.
        // Estrategia: BFS y detectar si después de ver un null vemos un no-null
        public boolean esArbolCompleto() {
            if (raiz == null) return true;
            
            Queue<Nodo> cola = new LinkedList<>();
            cola.offer(raiz);
            boolean viNull = false;
            
            while (!cola.isEmpty()) {
                Nodo actual = cola.poll();
                
                if (actual == null) {
                    viNull = true;
                } else {
                    if (viNull) return false;  // después de null, apareció un nodo
                    cola.offer(actual.izquierdo);
                    cola.offer(actual.derecho);
                }
            }
            return true;
        }
    }
    
    public static void main(String[] args) {
        /*
         *         1
         *        / \
         *       2   3
         *      / \   \
         *     4   5   6
         */
        ArbolBinario arbol = new ArbolBinario();
        arbol.raiz = new ArbolBinario.Nodo(1);
        arbol.raiz.izquierdo = new ArbolBinario.Nodo(2);
        arbol.raiz.derecho = new ArbolBinario.Nodo(3);
        arbol.raiz.izquierdo.izquierdo = new ArbolBinario.Nodo(4);
        arbol.raiz.izquierdo.derecho = new ArbolBinario.Nodo(5);
        arbol.raiz.derecho.derecho = new ArbolBinario.Nodo(6);
        
        System.out.println("Altura: " + arbol.altura() + " (esperado: 2)");
        System.out.println("Hojas: " + arbol.contarHojas() + " (esperado: 3 → 4, 5, 6)");
        System.out.println("¿Completo?: " + arbol.esArbolCompleto() + " (esperado: false)");
        
        ArbolBinario espejado = arbol.espejo();
        System.out.println("Espejo InOrder: " + espejado.inOrder() + " (esperado: [6, 3, 2, 5, 1, 4])");
        // Ojo: el inorder del espejo NO es simplemente el reverso del inorder original
        // El inorder del espejo es: derecho original, raíz, izquierdo original
        
        // Casos borde
        ArbolBinario vacio = new ArbolBinario();
        System.out.println("Vacío - altura: " + vacio.altura() + " (esperado: -1)");
        System.out.println("Vacío - hojas: " + vacio.contarHojas() + " (esperado: 0)");
        System.out.println("Vacío - completo: " + vacio.esArbolCompleto() + " (esperado: true)");
        
        // Árbol COMPLETO de prueba
        ArbolBinario completo = new ArbolBinario();
        completo.raiz = new ArbolBinario.Nodo(1);
        completo.raiz.izquierdo = new ArbolBinario.Nodo(2);
        completo.raiz.derecho = new ArbolBinario.Nodo(3);
        completo.raiz.izquierdo.izquierdo = new ArbolBinario.Nodo(4);
        completo.raiz.izquierdo.derecho = new ArbolBinario.Nodo(5);
        completo.raiz.derecho.izquierdo = new ArbolBinario.Nodo(6);
        System.out.println("Completo válido: " + completo.esArbolCompleto() + " (esperado: true)");
        
        // Casi completo pero falta un hijo derecho
        ArbolBinario casiCompleto = new ArbolBinario();
        casiCompleto.raiz = new ArbolBinario.Nodo(1);
        casiCompleto.raiz.izquierdo = new ArbolBinario.Nodo(2);
        casiCompleto.raiz.derecho = new ArbolBinario.Nodo(3);
        casiCompleto.raiz.izquierdo.izquierdo = new ArbolBinario.Nodo(4);
        // falta el hijo derecho de 4, pero está el izquierdo → sigue siendo completo
        casiCompleto.raiz.izquierdo.derecho = new ArbolBinario.Nodo(5);
        System.out.println("Casi completo: " + casiCompleto.esArbolCompleto() + " (esperado: true)");
    }
}
