/**
 * Ej09: Sistema de Recomendación de Películas (⭐⭐⭐⭐⭐)
 *
 * Dadas calificaciones de usuarios a películas (usuario, película, puntaje 1-5):
 *
 *   (a) Cargar datos en estructuras eficientes
 *   (b) Encontrar las k películas MEJOR calificadas (Heap)
 *   (c) Encontrar usuarios con gustos SIMILARES
 *       (intersección de conjuntos de películas que vieron)
 *   (d) Recomendar películas: películas que usuarios similares vieron
 *       y el usuario NO
 *
 * Pistas:
 *   - HashMap<String, Map<String, Integer>>: usuario -> (película -> puntaje)
 *   - HashMap<String, Set<String>>: usuario -> conjunto de películas que vió
 *   - HashMap<String, List<Integer>>: película -> lista de puntajes
 *   - MaxHeap para top k películas
 *   - Similitud: |A ∩ B| / |A ∪ B| (Índice de Jaccard) sobre conjuntos
 *
 * CASOS BORDE:
 *   - Usuario que vió todas las películas (no hay nada que recomendar)
 *   - Usuario que no vió ninguna
 *   - Usuario que no existe
 *   - k mayor a la cantidad de películas
 *   - Películas sin calificaciones
 */
import java.util.*;

public class Ej09_RecomendacionPeliculas {

    // usuario -> (pelicula -> puntaje)
    private Map<String, Map<String, Integer>> datos;
    // usuario -> Set<peliculas que vio>
    private Map<String, Set<String>> peliculasPorUsuario;
    // pelicula -> lista de puntajes
    private Map<String, List<Integer>> puntajesPorPelicula;

    public Ej09_RecomendacionPeliculas() {
        this.datos = new HashMap<>();
        this.peliculasPorUsuario = new HashMap<>();
        this.puntajesPorPelicula = new HashMap<>();
    }

    // (a) Cargar una calificación
    public void agregarCalificacion(String usuario, String pelicula, int puntaje) {
        // TODO: actualizar los 3 mapas
    }

    // (b) Top k películas mejor calificadas (por puntaje promedio)
    public List<String> topKPeliculas(int k) {
        // TODO: 1. Calcular promedio por película
        // 2. MaxHeap ordenado por promedio descendente
        // 3. Extraer k elementos
        return null;
    }

    // (c) Similitud entre dos usuarios (Índice de Jaccard)
    public double similitud(String u1, String u2) {
        // TODO: |A ∩ B| / |A ∪ B|
        // A = set de películas que vio u1
        // B = set de películas que vio u2
        return 0.0;
    }

    // (d) Recomendar películas para un usuario
    public List<String> recomendar(String usuario, int maxRecomendaciones) {
        // TODO: 1. Encontrar el usuario más similar
        // 2. De las películas que ese usuario vió, filtrar las que usuario NO vió
        // 3. Devolver hasta maxRecomendaciones
        return null;
    }

    public static void main(String[] args) {
        // TODO: cargar datos de ejemplo, probar top k, similitud, recomendaciones
        System.out.println("Ej09: Sistema de Recomendación de Películas");
    }
}
