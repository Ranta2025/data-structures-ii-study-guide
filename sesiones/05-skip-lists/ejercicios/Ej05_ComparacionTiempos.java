// Comparar tiempos de Skip List vs ArrayList<Integer>
// para búsqueda, inserción y eliminación.
// Pista: usá System.nanoTime() para medir tiempos precisos.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Ej05_ComparacionTiempos {

    // TODO: implementar Skip List acá adentro (copiar de ejercicio anterior)
    // o importarla.

    public static void main(String[] args) {
        Random rand = new Random(42);
        int N = 10000;
        int[] datos = new int[N];
        for (int i = 0; i < N; i++) {
            datos[i] = rand.nextInt(N * 10);
        }

        // ---- Skip List ----
        // TODO: crear Skip List, insertar datos, medir tiempo

        // ---- ArrayList ----
        // TODO: crear ArrayList, insertar datos, medir tiempo

        // ---- Comparar búsqueda ----
        // TODO: buscar 1000 valores aleatorios y medir tiempo en cada estructura

        // ---- Comparar eliminación ----
        // TODO: eliminar 100 valores y medir tiempo

        // TODO: mostrar resultados en tabla
        System.out.println("Estructura | Inserción | Búsqueda (1000) | Eliminación");
        System.out.println("-----------+-----------+-----------------+-------------");
        System.out.println("Skip List  |  -        |  -              |  -");
        System.out.println("ArrayList  |  -        |  -              |  -");
    }
}
