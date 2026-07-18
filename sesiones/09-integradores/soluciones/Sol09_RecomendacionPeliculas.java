/**
 * Ej09: Sistema de Recomendación de Películas (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - HashMap<String, Map<String, Integer>>: usuario → (película → puntaje)
 *   - HashMap<String, Set<String>>: usuario → conjunto de películas vistas
 *   - HashMap<String, List<Integer>>: película → lista de puntajes
 *   - MaxHeap para top k películas (por promedio)
 *   - Índice de Jaccard (|A∩B| / |A∪B|) para similitud entre usuarios
 *
 * Complejidad:
 *   - Carga: O(1) por calificación
 *   - Top K: O(m + m log k) donde m = cantidad de películas
 *   - Similitud: O(min(|A|,|B|)) para intersección
 *   - Recomendar: O(u * s) donde u = usuarios, s = tamaño promedio de sets
 *
 * Espacio: O(total de calificaciones)
 */
import java.util.*;

public class Sol09_RecomendacionPeliculas {

    private Map<String, Map<String, Integer>> datos;
    private Map<String, Set<String>> peliculasPorUsuario;
    private Map<String, List<Integer>> puntajesPorPelicula;

    public Sol09_RecomendacionPeliculas() {
        this.datos = new HashMap<>();
        this.peliculasPorUsuario = new HashMap<>();
        this.puntajesPorPelicula = new HashMap<>();
    }

    public void agregarCalificacion(String usuario, String pelicula, int puntaje) {
        datos.putIfAbsent(usuario, new HashMap<>());
        datos.get(usuario).put(pelicula, puntaje);

        peliculasPorUsuario.putIfAbsent(usuario, new HashSet<>());
        peliculasPorUsuario.get(usuario).add(pelicula);

        puntajesPorPelicula.putIfAbsent(pelicula, new ArrayList<>());
        puntajesPorPelicula.get(pelicula).add(puntaje);
    }

    // (b) Top K películas por promedio
    public List<String> topKPeliculas(int k) {
        PriorityQueue<Map.Entry<String, Double>> heap = new PriorityQueue<>(
            (a, b) -> Double.compare(a.getValue(), b.getValue()) // min-heap
        );

        for (Map.Entry<String, List<Integer>> e : puntajesPorPelicula.entrySet()) {
            double promedio = e.getValue().stream().mapToInt(Integer::intValue).average().orElse(0);
            if (heap.size() < k) {
                heap.add(new AbstractMap.SimpleEntry<>(e.getKey(), promedio));
            } else if (promedio > heap.peek().getValue()) {
                heap.poll();
                heap.add(new AbstractMap.SimpleEntry<>(e.getKey(), promedio));
            }
        }

        List<String> resultado = new ArrayList<>();
        while (!heap.isEmpty()) {
            resultado.add(0, heap.poll().getKey());
        }
        return resultado;
    }

    // (c) Similitud de Jaccard
    public double similitud(String u1, String u2) {
        Set<String> a = peliculasPorUsuario.get(u1);
        Set<String> b = peliculasPorUsuario.get(u2);
        if (a == null || b == null) return 0.0;

        Set<String> interseccion = new HashSet<>(a);
        interseccion.retainAll(b);

        Set<String> union = new HashSet<>(a);
        union.addAll(b);

        return union.isEmpty() ? 0.0 : (double) interseccion.size() / union.size();
    }

    // (d) Recomendar películas
    public List<String> recomendar(String usuario, int maxRecomendaciones) {
        if (!peliculasPorUsuario.containsKey(usuario)) return new ArrayList<>();

        String masSimilar = null;
        double maxSim = -1;
        for (String otro : peliculasPorUsuario.keySet()) {
            if (otro.equals(usuario)) continue;
            double s = similitud(usuario, otro);
            if (s > maxSim) {
                maxSim = s;
                masSimilar = otro;
            }
        }

        if (masSimilar == null || maxSim == 0) return new ArrayList<>();

        Set<String> vistas = peliculasPorUsuario.get(usuario);
        Set<String> delOtro = peliculasPorUsuario.get(masSimilar);

        // Películas que el similar vió y el usuario no (ordenadas por puntaje)
        PriorityQueue<Map.Entry<String, Double>> heap = new PriorityQueue<>(
            (a, b) -> Double.compare(b.getValue(), a.getValue())
        );

        for (String peli : delOtro) {
            if (!vistas.contains(peli)) {
                double promedio = puntajesPorPelicula.get(peli).stream()
                    .mapToInt(Integer::intValue).average().orElse(0);
                heap.add(new AbstractMap.SimpleEntry<>(peli, promedio));
            }
        }

        List<String> recomendaciones = new ArrayList<>();
        for (int i = 0; i < maxRecomendaciones && !heap.isEmpty(); i++) {
            recomendaciones.add(heap.poll().getKey());
        }
        return recomendaciones;
    }

    public static void main(String[] args) {
        Sol09_RecomendacionPeliculas sr = new Sol09_RecomendacionPeliculas();

        sr.agregarCalificacion("Alice", "Matrix", 5);
        sr.agregarCalificacion("Alice", "Inception", 4);
        sr.agregarCalificacion("Alice", "Interstellar", 5);
        sr.agregarCalificacion("Bob", "Matrix", 4);
        sr.agregarCalificacion("Bob", "Inception", 5);
        sr.agregarCalificacion("Bob", "Shrek", 3);
        sr.agregarCalificacion("Charlie", "Matrix", 3);
        sr.agregarCalificacion("Charlie", "Shrek", 5);
        sr.agregarCalificacion("Charlie", "ToyStory", 4);

        System.out.println("Top 2 películas: " + sr.topKPeliculas(2));
        System.out.println("Similitud Alice-Bob: " + sr.similitud("Alice", "Bob"));
        System.out.println("Similitud Alice-Charlie: " + sr.similitud("Alice", "Charlie"));
        System.out.println("Recomendaciones para Alice: " + sr.recomendar("Alice", 2));

        System.out.println("Sol09: Sistema de Recomendación OK");
    }
}
