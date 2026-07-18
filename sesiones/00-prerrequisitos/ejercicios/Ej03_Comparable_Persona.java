/**
 * Orden Natural con Comparable (⭐)
 * 
 * Implementá la clase Persona con: nombre, edad, DNI.
 * Hacé que implemente Comparable<Persona> usando el orden natural por edad.
 * Si dos personas tienen la misma edad, desempatá por nombre (alfabéticamente).
 * Usá Integer.compare() y String.compareTo(), NUNCA a - b.
 * 
 * Después ordená un arreglo de Personas con Arrays.sort().
 */
import java.util.Arrays;

public class Ej03_Comparable_Persona {
    // TODO: implementar Persona con Comparable
    
    public static void main(String[] args) {
        Persona[] personas = {
            new Persona("Ana", 25, "12345678"),
            new Persona("Carlos", 30, "87654321"),
            new Persona("Beatriz", 22, "11223344"),
            new Persona("David", 25, "44332211")
        };
        
        System.out.println("Antes de ordenar:");
        for (Persona p : personas) {
            System.out.println("  " + p);
        }
        
        Arrays.sort(personas);
        
        System.out.println("Después de ordenar (por edad, luego nombre):");
        for (Persona p : personas) {
            System.out.println("  " + p);
        }
        // Esperado: Beatriz(22), Ana(25), David(25), Carlos(30)
    }
}
