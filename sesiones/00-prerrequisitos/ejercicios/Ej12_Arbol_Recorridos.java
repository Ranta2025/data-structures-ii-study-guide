/**
 * Recorridos de Árbol Binario (⭐⭐)
 * 
 * Implementá un árbol binario de enteros con los siguientes recorridos
 * recursivos:
 * 
 * 1. inOrder()     → izquierdo, raíz, derecho
 * 2. preOrder()    → raíz, izquierdo, derecho
 * 3. postOrder()   → izquierdo, derecho, raíz
 * 4. bfs()         → por niveles (usando una cola)
 * 
 * También implementá un método que devuelva el resultado como
 * List<Integer> en lugar de imprimirlo (útil para tests).
 */
import java.util.*;

public class Ej12_Arbol_Recorridos {
    // TODO: implementar clase ArbolBinario con Nodo interno
    
    public static void main(String[] args) {
        /*
         * Construir este árbol:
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
        
        // Pruebas de recorridos
        System.out.println("InOrder:    " + arbol.inOrder() + " (esperado: [4, 2, 5, 1, 3, 6])");
        System.out.println("PreOrder:   " + arbol.preOrder() + " (esperado: [1, 2, 4, 5, 3, 6])");
        System.out.println("PostOrder:  " + arbol.postOrder() + " (esperado: [4, 5, 2, 6, 3, 1])");
        System.out.println("BFS:        " + arbol.bfs() + " (esperado: [1, 2, 3, 4, 5, 6])");
        
        // Árbol vacío
        ArbolBinario vacio = new ArbolBinario();
        System.out.println("Vacío InOrder: " + vacio.inOrder() + " (esperado: [])");
        System.out.println("Vacío BFS: " + vacio.bfs() + " (esperado: [])");
        
        // Árbol de un solo nodo
        ArbolBinario solo = new ArbolBinario();
        solo.raiz = new ArbolBinario.Nodo(99);
        System.out.println("Solo nodo InOrder: " + solo.inOrder() + " (esperado: [99])");
    }
    
    // --- Clases para implementar ---
    static class ArbolBinario {
        Nodo raiz;
        
        static class Nodo {
            int valor;
            Nodo izquierdo, derecho;
            Nodo(int valor) { this.valor = valor; }
        }
        
        // TODO: inOrder() → List<Integer>
        // TODO: preOrder() → List<Integer>
        // TODO: postOrder() → List<Integer>
        // TODO: bfs() → List<Integer>
    }
}
