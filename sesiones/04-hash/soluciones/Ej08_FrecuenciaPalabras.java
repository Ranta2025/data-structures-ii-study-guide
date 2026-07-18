import java.util.*;

/**
 * Ej08: Contar frecuencia de palabras (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Usa HashMap para contar frecuencias de palabras en un texto.
 * Ignora mayúsculas/minúsculas y puntuación.
 *
 * Complejidad: O(n) donde n = cantidad de palabras
 */
public class Ej08_FrecuenciaPalabras {

    public static Map<String, Integer> contarFrecuencias(String texto) {
        Map<String, Integer> freq = new HashMap<>();

        if (texto == null || texto.trim().isEmpty()) {
            return freq;
        }

        String limpio = texto.toLowerCase()
            .replaceAll("[^a-záéíóúña-z0-9\\s]", " ")
            .trim();

        String[] palabras = limpio.split("\\s+");

        for (String palabra : palabras) {
            if (!palabra.isEmpty()) {
                freq.put(palabra, freq.getOrDefault(palabra, 0) + 1);
            }
        }

        return freq;
    }

    public static void imprimirFrecuencias(Map<String, Integer> freq) {
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(freq.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        System.out.println("Frecuencia de palabras:");
        System.out.println("-----------------------");
        for (Map.Entry<String, Integer> e : lista) {
            System.out.printf("  %-15s → %d%n", e.getKey(), e.getValue());
        }
    }

    public static void main(String[] args) {
        // Texto de prueba
        String texto = "El gato caza al ratón. El ratón huye del gato. "
            + "El perro mira al gato. El gato mira al perro. "
            + "El ratón y el perro son amigos del gato.";

        Map<String, Integer> freq = contarFrecuencias(texto);

        assert freq.get("el") == 6;
        assert freq.get("gato") == 5;
        assert freq.get("ratón") == 3;
        assert freq.get("perro") == 3;
        assert freq.get("al") == 3;
        assert freq.get("caza") == 1;
        assert freq.get("huye") == 1;
        assert freq.get("del") == 2;
        assert freq.get("mira") == 2;

        assert freq.size() == 12;

        imprimirFrecuencias(freq);

        // Texto vacío
        Map<String, Integer> vacio = contarFrecuencias("");
        assert vacio.isEmpty();

        // Texto con solo signos
        Map<String, Integer> signos = contarFrecuencias("!!! ??? ...");
        assert signos.isEmpty();

        // Una sola palabra
        Map<String, Integer> unica = contarFrecuencias("SOLO");
        assert unica.get("solo") == 1;

        // Mayúsculas mezcladas
        Map<String, Integer> mixed = contarFrecuencias("Hola hOLA HOLa hoLA");
        assert mixed.get("hola") == 4;

        System.out.println("Ej08: Frecuencia de palabras SOLUCIÓN OK");
    }
}
