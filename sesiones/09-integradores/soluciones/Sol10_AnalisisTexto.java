/**
 * Ej10: Análisis de Texto (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - HashMap<String, Integer> para frecuencia de palabras
 *   - MinHeap de tamaño k para palabras más frecuentes
 *   - HashMap<Character, Integer> para verificar anagramas
 *   - QuickSort manual sobre arreglo de PalabraFrecuencia (orden descendente)
 *
 * Complejidad:
 *   - Contar palabras: O(n)
 *   - Top K: O(n + m log k) donde m = palabras distintas
 *   - Anagramas: O(n + m)
 *   - QuickSort: O(m log m) promedio
 *
 * Espacio: O(m) donde m = palabras distintas
 */
import java.util.*;

public class Sol10_AnalisisTexto {

    static class PalabraFrecuencia implements Comparable<PalabraFrecuencia> {
        String palabra;
        int frecuencia;
        PalabraFrecuencia(String palabra, int frecuencia) {
            this.palabra = palabra;
            this.frecuencia = frecuencia;
        }
        public int compareTo(PalabraFrecuencia o) {
            return this.frecuencia - o.frecuencia;
        }
    }

    // (a) Contar palabras
    public Map<String, Integer> contarPalabras(String texto) {
        Map<String, Integer> frec = new HashMap<>();
        String[] palabras = texto.toLowerCase().split("\\W+");
        for (String p : palabras) {
            if (!p.isEmpty()) {
                frec.put(p, frec.getOrDefault(p, 0) + 1);
            }
        }
        return frec;
    }

    // (b) Top K con min-heap
    public List<String> topKPalabras(String texto, int k) {
        Map<String, Integer> frec = contarPalabras(texto);
        if (k <= 0 || frec.isEmpty()) return new ArrayList<>();

        PriorityQueue<Map.Entry<String, Integer>> heap = new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );

        for (Map.Entry<String, Integer> e : frec.entrySet()) {
            if (heap.size() < k) {
                heap.add(e);
            } else if (e.getValue() > heap.peek().getValue()) {
                heap.poll();
                heap.add(e);
            }
        }

        List<String> resultado = new ArrayList<>();
        while (!heap.isEmpty()) {
            resultado.add(0, heap.poll().getKey());
        }
        return resultado;
    }

    // (c) Anagramas
    public boolean sonAnagramas(String t1, String t2) {
        Map<Character, Integer> m1 = contarLetras(t1);
        Map<Character, Integer> m2 = contarLetras(t2);
        return m1.equals(m2);
    }

    private Map<Character, Integer> contarLetras(String texto) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : texto.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }
        return map;
    }

    // (d) QuickSort por frecuencia (descendente)
    public List<PalabraFrecuencia> ordenarPorFrecuencia(String texto) {
        Map<String, Integer> frec = contarPalabras(texto);
        PalabraFrecuencia[] arr = new PalabraFrecuencia[frec.size()];
        int i = 0;
        for (Map.Entry<String, Integer> e : frec.entrySet()) {
            arr[i++] = new PalabraFrecuencia(e.getKey(), e.getValue());
        }
        quickSort(arr, 0, arr.length - 1);
        return Arrays.asList(arr);
    }

    private void quickSort(PalabraFrecuencia[] arr, int low, int high) {
        if (low < high) {
            int pi = particion(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int particion(PalabraFrecuencia[] arr, int low, int high) {
        int pivot = arr[high].frecuencia;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].frecuencia >= pivot) {
                i++;
                PalabraFrecuencia temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        PalabraFrecuencia temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        String texto = "Este es un texto de ejemplo para analisis de texto. "
            + "Este texto contiene palabras repetidas y palabras unicas. "
            + "Analisis de texto es importante para entender el contenido.";

        Sol10_AnalisisTexto at = new Sol10_AnalisisTexto();

        System.out.println("Frecuencias: " + at.contarPalabras(texto));
        System.out.println("Top 3 palabras: " + at.topKPalabras(texto, 3));

        System.out.println("¿Son anagramas? 'listen' vs 'silent': "
            + at.sonAnagramas("listen", "silent"));
        System.out.println("¿Son anagramas? 'hello' vs 'world': "
            + at.sonAnagramas("hello", "world"));

        System.out.println("Ordenado por frecuencia:");
        for (PalabraFrecuencia pf : at.ordenarPorFrecuencia(texto)) {
            System.out.println("  " + pf.palabra + ": " + pf.frecuencia);
        }

        // Caso borde: texto vacío
        System.out.println("Texto vacío top 3: " + at.topKPalabras("", 3));

        System.out.println("Sol10: Análisis de Texto OK");
    }
}
