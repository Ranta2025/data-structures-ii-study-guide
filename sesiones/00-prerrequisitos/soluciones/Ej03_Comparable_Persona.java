/**
 * Orden Natural con Comparable (⭐)
 * 
 * Implementá la clase Persona con: nombre, edad, DNI.
 * Hacé que implemente Comparable<Persona> usando el orden natural por edad.
 * Si dos personas tienen la misma edad, desempatá por nombre (alfabéticamente).
 * 
 * ¿Por qué Integer.compare() y NO a - b?
 * a - b puede causar overflow si a es muy grande positivo y b muy grande negativo.
 * Integer.compare() maneja esto correctamente devolviendo -1, 0, 1.
 */
import java.util.Arrays;

public class Ej03_Comparable_Persona {
    static class Persona implements Comparable<Persona> {
        String nombre;
        int edad;
        String dni;
        
        Persona(String nombre, int edad, String dni) {
            this.nombre = nombre;
            this.edad = edad;
            this.dni = dni;
        }
        
        // Orden natural: por edad ASC, luego nombre ASC
        @Override
        public int compareTo(Persona otra) {
            // Primero comparo por edad — uso Integer.compare() para evitar overflow
            int cmpEdad = Integer.compare(this.edad, otra.edad);
            if (cmpEdad != 0) return cmpEdad;
            // Desempate por nombre (compareTo de String ya es seguro)
            return this.nombre.compareTo(otra.nombre);
        }
        
        @Override
        public String toString() {
            return String.format("%s(%d, DNI:%s)", nombre, edad, dni);
        }
    }
    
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
