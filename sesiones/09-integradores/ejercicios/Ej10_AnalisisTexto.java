/**
 * Ej10: Análisis de Texto (⭐⭐⭐⭐)
 *
 * Dado un archivo de texto (String):
 *
 *   (a) Contar frecuencia de cada palabra (HashMap<String, Integer>)
 *       - Normalizar: pasar a minúsculas, ignorar puntuación
 *   (b) Encontrar las k palabras más frecuentes (Heap)
 *   (c) Verificar si dos textos son anagramas
 *       (mismas letras con mismas frecuencias = HashMap<Character, Integer>)
 *   (d) Ordenar las palabras por frecuencia descendente
 *       (QuickSort sobre arreglo de objetos)
 *
 * Pistas:
 *   - split("\\W+") para separar palabras
 *   - toLowerCase() para normalizar
 *   - HashMap<Character, Integer> para anagramas
 *   - MinHeap de tamaño k para palabras más frecuentes
 *   - QuickSort implementado manualmente
 *
 * CASOS BORDE:
 *   - Texto vacío
 *   - Texto con solo signos de puntuación
 *   - Texto con una sola palabra repetida
 *   - Anagramas: "listen" vs "silent" (true), "hello" vs "world" (false)
 *   - Muchas palabras con la misma frecuencia
 */
import java.util.*;

public class Ej10_AnalisisTexto {

    static class PalabraFrecuencia implements Comparable<PalabraFrecuencia> {
        String palabra;
        int frecuencia;

        PalabraFrecuencia(String palabra, int frecuencia) {
            this.palabra = palabra;
            this.frecuencia = frecuencia;
        }

        public int compareTo(PalabraFrecuencia o) {
            return this.frecuencia - o.frecuencia;  // ascendente (para min-heap)
        }
    }

    // (a) Contar frecuencias de palabras
    public Map<String, Integer> contarPalabras(String texto) {
        // TODO: split, normalizar, contar en HashMap
        return null;
    }

    // (b) Top k palabras más frecuentes (min-heap de tamaño k)
    public List<String> topKPalabras(String texto, int k) {
        // TODO: 1. contarPalabras(texto)
        // 2. PriorityQueue<PalabraFrecuencia> min-heap
        // 3. Insertar las primeras k
        // 4. Para el resto, si frecuencia > raíz, poll y add
        // 5. Devolver las palabras (orden descendente de frecuencia)
        return null;
    }

    // (c) Verificar si dos textos son anagramas
    public boolean sonAnagramas(String t1, String t2) {
        // TODO: HashMap<Character, Integer> para cada texto
        // Comparar los mapas
        return false;
    }

    // (d) Ordenar palabras por frecuencia con QuickSort
    public List<PalabraFrecuencia> ordenarPorFrecuencia(String texto) {
        // TODO: 1. contarPalabras
        // 2. Convertir a PalabraFrecuencia[]
        // 3. QuickSort descendente por frecuencia
        return null;
    }

    private void quickSort(PalabraFrecuencia[] arr, int low, int high) {
        // TODO: implementar QuickSort
    }

    private int particion(PalabraFrecuencia[] arr, int low, int high) {
        // TODO: pivote, partición, devolver índice del pivote
        return 0;
    }

    public static void main(String[] args) {
        // TODO: probar con textos de ejemplo
        System.out.println("Ej10: Análisis de Texto");
    }
}
