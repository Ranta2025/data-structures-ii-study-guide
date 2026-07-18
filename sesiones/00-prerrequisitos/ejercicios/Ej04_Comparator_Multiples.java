/**
 * Múltiples Criterios con Comparator (⭐⭐)
 * 
 * Usando la misma clase Persona del ejercicio anterior (copiala acá),
 * implementá MÚLTIPLES formas de ordenar usando Comparator:
 * 
 * 1. Por nombre (alfabético)  → Comparator.comparing()
 * 2. Por edad descendente     → Comparator.comparingInt().reversed()
 * 3. Por DNI (numérico)       → Comparator.comparingInt()
 * 4. Por edad, luego nombre   → Comparator.comparingInt().thenComparing()
 * 
 * Probá cada orden con Arrays.sort() o List.sort().
 */
import java.util.Arrays;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class Ej04_Comparator_Multiples {
    // TODO: implementar Persona acá (sin Comparable, o con — pero vamos a usar Comparator)
    
    public static void main(String[] args) {
        List<Persona> lista = Arrays.asList(
            new Persona("Carlos", 30, "87654321"),
            new Persona("Ana", 25, "12345678"),
            new Persona("Beatriz", 22, "11223344"),
            new Persona("David", 25, "44332211"),
            new Persona("Elena", 35, "99887766")
        );
        
        // TODO: ordenar por nombre y mostrar
        System.out.println("Por nombre:");
        // lista.sort(...)
        // imprimir
        
        // TODO: ordenar por edad descendente
        System.out.println("Por edad DESC:");
        // ...
        
        // TODO: ordenar por edad, luego nombre
        System.out.println("Por edad ASC, luego nombre:");
        // ...
    }
    
    // --- Clase Persona (copiar de Ej03 o reimplementar) ---
    static class Persona {
        String nombre;
        int edad;
        String dni;
        
        Persona(String nombre, int edad, String dni) {
            this.nombre = nombre;
            this.edad = edad;
            this.dni = dni;
        }
        
        @Override
        public String toString() {
            return String.format("%s(%d, DNI:%s)", nombre, edad, dni);
        }
    }
}
