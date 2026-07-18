/**
 * Recorridos de Árbol Binario (⭐⭐)
 * 
 * Los 4 recorridos fundamentales:
 * 
 * InOrder:   izquierdo → raíz → derecho
 * PreOrder:  raíz → izquierdo → derecho
 * PostOrder: izquierdo → derecho → raíz
 * BFS:       por niveles (usa cola)
 * 
 * Los recorridos DFS (in, pre, post) se implementan naturalmente con
 * recursión. BFS se implementa con una cola explícita.
 * 
 * ¿Para qué sirve cada uno?
 * - InOrder en BST → elementos ordenados
 * - PreOrder → serializar árbol (se puede reconstruir fácilmente)
 * - PostOrder → borrar/liberar nodos (primero hijos, después padres)
 * - BFS → encontrar camino más corto, recorrer por niveles
 */
import java.util.*;

public class Ej12_Arbol_Recorridos {
    
    static class ArbolBinario {
        Nodo raiz;
        
        static class Nodo {
            int valor;
            Nodo izquierdo, derecho;
            Nodo(int valor) { this.valor = valor; }
        }
        
        public List<Integer> inOrder() {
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
        
        public List<Integer> preOrder() {
            List<Integer> res = new ArrayList<>();
            preOrder(raiz, res);
            return res;
        }
        private void preOrder(Nodo n, List<Integer> res) {
            if (n == null) return;
            res.add(n.valor);
            preOrder(n.izquierdo, res);
            preOrder(n.derecho, res);
        }
        
        public List<Integer> postOrder() {
            List<Integer> res = new ArrayList<>();
            postOrder(raiz, res);
            return res;
        }
        private void postOrder(Nodo n, List<Integer> res) {
            if (n == null) return;
            postOrder(n.izquierdo, res);
            postOrder(n.derecho, res);
            res.add(n.valor);
        }
        
        // BFS usa una cola explícita
        // En cada nivel, encolamos los hijos izquierdo y derecho
        public List<Integer> bfs() {
            List<Integer> res = new ArrayList<>();
            if (raiz == null) return res;
            
            Queue<Nodo> cola = new LinkedList<>();
            cola.offer(raiz);
            
            while (!cola.isEmpty()) {
                Nodo actual = cola.poll();
                res.add(actual.valor);
                if (actual.izquierdo != null) cola.offer(actual.izquierdo);
                if (actual.derecho != null) cola.offer(actual.derecho);
            }
            return res;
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
}
