/**
 * Ej07: Compresión de Archivos (Huffman) (⭐⭐⭐⭐)
 *
 * Implementar la codificación de Huffman para comprimir texto:
 *
 *   (a) Contar frecuencias de cada caracter (HashMap<Character, Integer>)
 *   (b) Construir árbol de Huffman (MinHeap de nodos)
 *   (c) Generar códigos binarios (recorrido DFS del árbol)
 *   (d) Comprimir y descomprimir un texto
 *
 * Pistas:
 *   - Nodo: caracter, frecuencia, izquierdo, derecho
 *   - MinHeap: comparar por frecuencia
 *   - Construir: extraer los 2 de menor frecuencia, combinar, reinsertar
 *   - Hasta que quede 1 nodo (la raíz)
 *   - Códigos: izquierda = "0", derecha = "1"
 *
 * CASOS BORDE:
 *   - Texto vacío
 *   - Un solo caracter repetido
 *   - Dos caracteres distintos
 *   - Caracteres especiales (espacios, saltos de línea, mayúsculas/minúsculas)
 *   - Texto con muchos caracteres distintos
 */
import java.util.*;

public class Ej07_CompresionHuffman {

    static class Nodo implements Comparable<Nodo> {
        char caracter;
        int frecuencia;
        Nodo izquierdo, derecho;

        Nodo(char caracter, int frecuencia) {
            this.caracter = caracter;
            this.frecuencia = frecuencia;
        }

        Nodo(int frecuencia, Nodo izquierdo, Nodo derecho) {
            this.caracter = '\0';  // nodo interno
            this.frecuencia = frecuencia;
            this.izquierdo = izquierdo;
            this.derecho = derecho;
        }

        boolean esHoja() {
            return izquierdo == null && derecho == null;
        }

        public int compareTo(Nodo o) {
            return this.frecuencia - o.frecuencia;
        }
    }

    private Map<Character, String> codigos;
    private Nodo raiz;

    public Ej07_CompresionHuffman() {
        this.codigos = new HashMap<>();
        this.raiz = null;
    }

    // (a) Contar frecuencias
    public Map<Character, Integer> contarFrecuencias(String texto) {
        // TODO: HashMap<Character, Integer> con frecuencias
        return null;
    }

    // (b) Construir árbol de Huffman
    public void construirArbol(Map<Character, Integer> frecuencias) {
        // TODO: 1. Crear PriorityQueue<Nodo>
        // 2. Por cada entrada: agregar new Nodo(caracter, frecuencia)
        // 3. Mientras heap.size > 1:
        //    a. Extraer los dos menores
        //    b. Crear nodo interno con suma de frecuencias
        //    c. Reinsertar
        // 4. raiz = heap.poll()
    }

    // (c) Generar códigos (DFS)
    public void generarCodigos() {
        // TODO: llamar a recorrer(raiz, ""), llenar this.codigos
    }

    private void recorrer(Nodo nodo, String codigo) {
        // TODO: si es hoja, codigos.put(nodo.caracter, codigo)
        // si no, recorrer izquierdo con codigo+"0" y derecho con codigo+"1"
    }

    // (d) Comprimir
    public String comprimir(String texto) {
        // TODO: reemplazar cada caracter por su código binario
        return null;
    }

    // (e) Descomprimir
    public String descomprimir(String binario) {
        // TODO: recorrer el árbol según bits '0' (izquierda) y '1' (derecha)
        // Cuando llega a una hoja, agregar el caracter al resultado y volver a la raíz
        return null;
    }

    public static void main(String[] args) {
        // TODO: probar con texto de ejemplo, mostrar compresión y descompresión
        System.out.println("Ej07: Compresión Huffman");
    }
}
