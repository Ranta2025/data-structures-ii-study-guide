/**
 * Ej07: Compresión de Archivos (Huffman) (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - HashMap<Character, Integer> para frecuencias
 *   - PriorityQueue<Nodo> (MinHeap) para construir el árbol de Huffman
 *   - Recorrido DFS (preorder) para generar los códigos binarios
 *   - Recorrido del árbol para descomprimir
 *
 * Complejidad:
 *   - Conteo de frecuencias: O(n)
 *   - Construcción del árbol: O(m log m) donde m = caracteres distintos
 *   - Generación de códigos: O(m)
 *   - Compresión: O(n)
 *   - Descompresión: O(n)
 *   - Total: O(n + m log m)
 *
 * Espacio: O(m) para el árbol + O(n) para el texto comprimido
 */
import java.util.*;

public class Sol07_CompresionHuffman {

    static class Nodo implements Comparable<Nodo> {
        char caracter;
        int frecuencia;
        Nodo izquierdo, derecho;

        Nodo(char caracter, int frecuencia) {
            this.caracter = caracter;
            this.frecuencia = frecuencia;
        }

        Nodo(int frecuencia, Nodo izquierdo, Nodo derecho) {
            this.caracter = '\0';
            this.frecuencia = frecuencia;
            this.izquierdo = izquierdo;
            this.derecho = derecho;
        }

        boolean esHoja() { return izquierdo == null && derecho == null; }

        public int compareTo(Nodo o) { return this.frecuencia - o.frecuencia; }
    }

    private Map<Character, String> codigos;
    private Nodo raiz;

    public Sol07_CompresionHuffman() {
        this.codigos = new HashMap<>();
        this.raiz = null;
    }

    public Map<Character, Integer> contarFrecuencias(String texto) {
        Map<Character, Integer> frec = new HashMap<>();
        for (char c : texto.toCharArray()) {
            frec.put(c, frec.getOrDefault(c, 0) + 1);
        }
        return frec;
    }

    public void construirArbol(Map<Character, Integer> frecuencias) {
        PriorityQueue<Nodo> heap = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> e : frecuencias.entrySet()) {
            heap.add(new Nodo(e.getKey(), e.getValue()));
        }

        while (heap.size() > 1) {
            Nodo a = heap.poll();
            Nodo b = heap.poll();
            Nodo interno = new Nodo(a.frecuencia + b.frecuencia, a, b);
            heap.add(interno);
        }

        raiz = heap.isEmpty() ? null : heap.poll();
    }

    public void generarCodigos() {
        codigos.clear();
        if (raiz != null) {
            recorrer(raiz, "");
        }
    }

    private void recorrer(Nodo nodo, String codigo) {
        if (nodo.esHoja()) {
            codigos.put(nodo.caracter, codigo);
            return;
        }
        if (nodo.izquierdo != null) recorrer(nodo.izquierdo, codigo + "0");
        if (nodo.derecho != null) recorrer(nodo.derecho, codigo + "1");
    }

    public String comprimir(String texto) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            sb.append(codigos.get(c));
        }
        return sb.toString();
    }

    public String descomprimir(String binario) {
        if (raiz == null) return "";
        StringBuilder sb = new StringBuilder();
        Nodo actual = raiz;
        for (char bit : binario.toCharArray()) {
            actual = (bit == '0') ? actual.izquierdo : actual.derecho;
            if (actual.esHoja()) {
                sb.append(actual.caracter);
                actual = raiz;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String texto = "ejemplo de compresion huffman";
        System.out.println("Texto original: '" + texto + "'");

        Sol07_CompresionHuffman h = new Sol07_CompresionHuffman();
        Map<Character, Integer> frec = h.contarFrecuencias(texto);
        System.out.println("Frecuencias: " + frec);

        h.construirArbol(frec);
        h.generarCodigos();
        System.out.println("Códigos: " + h.codigos);

        String comprimido = h.comprimir(texto);
        System.out.println("Comprimido (" + comprimido.length() + " bits): " + comprimido);

        String descomprimido = h.descomprimir(comprimido);
        System.out.println("Descomprimido: '" + descomprimido + "'");
        System.out.println("Coincide: " + texto.equals(descomprimido));

        // Caso borde: texto vacío
        Sol07_CompresionHuffman h2 = new Sol07_CompresionHuffman();
        h2.construirArbol(h2.contarFrecuencias(""));
        h2.generarCodigos();
        System.out.println("Texto vacío: '" + h2.descomprimir(h2.comprimir("")) + "'");

        System.out.println("Sol07: Compresión Huffman OK");
    }
}
