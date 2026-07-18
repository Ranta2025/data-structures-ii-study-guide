/**
 * Altura, Hojas y Espejo de Árbol Binario (⭐⭐)
 * 
 | Método | Descripción |
 |--------|-------------|
 | altura() | Máxima distancia de raíz a hoja (árbol vacío = -1, solo raíz = 0) |
 | contarHojas() | Cuenta nodos sin hijos |
 | espejo() | Invierte el árbol (intercambia izquierdo y derecho) — devuelve nuevo árbol |
 | esArbolCompleto() | Verifica si el árbol es COMPLETO (todos niveles llenos excepto quizás último) |
 * 
 * Todos los métodos deben ser recursivos.
 */
import java.util.*;

public class Ej13_Arbol_AlturaHojas {
    // TODO: agregar métodos a ArbolBinario
    
    public static void main(String[] args) {
        /*
         * Árbol de prueba:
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
        System.out.println("¿Completo?: " + arbol.esArbolCompleto() + " (esperado: false — falta hijo izq de 3)");
        
        // Espejo
        ArbolBinario espejado = arbol.espejo();
        System.out.println("Espejo InOrder: " + espejado.inOrder() + " (esperado: [6, 3, 1, 5, 2, 4])");
        
        // Casos borde
        ArbolBinario vacio = new ArbolBinario();
        System.out.println("Vacío - altura: " + vacio.altura() + " (esperado: -1)");
        System.out.println("Vacío - hojas: " + vacio.contarHojas() + " (esperado: 0)");
        System.out.println("Vacío - completo: " + vacio.esArbolCompleto() + " (esperado: true)");
        
        // Árbol completo de prueba
        ArbolBinario completo = new ArbolBinario();
        completo.raiz = new ArbolBinario.Nodo(1);
        completo.raiz.izquierdo = new ArbolBinario.Nodo(2);
        completo.raiz.derecho = new ArbolBinario.Nodo(3);
        completo.raiz.izquierdo.izquierdo = new ArbolBinario.Nodo(4);
        completo.raiz.izquierdo.derecho = new ArbolBinario.Nodo(5);
        completo.raiz.derecho.izquierdo = new ArbolBinario.Nodo(6);
        // Árbol completo (todos los niveles llenos excepto último, que se llena izq→der)
        System.out.println("Completo válido: " + completo.esArbolCompleto() + " (esperado: true)");
    }
    
    // --- Clases (extendidas de Ej12) ---
    static class ArbolBinario {
        Nodo raiz;
        
        static class Nodo {
            int valor;
            Nodo izquierdo, derecho;
            Nodo(int valor) { this.valor = valor; }
        }
        
        // --- Recorridos (de Ej12) ---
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
        
        // TODO: altura()
        // TODO: contarHojas()
        // TODO: espejo() → ArbolBinario
        // TODO: esArbolCompleto()
    }
}
