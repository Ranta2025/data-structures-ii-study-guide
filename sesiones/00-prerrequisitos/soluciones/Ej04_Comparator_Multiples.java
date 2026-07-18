/**
 * Múltiples Criterios con Comparator (⭐⭐)
 * 
 * Usando la misma clase Persona del ejercicio anterior (copiala acá),
 * implementá MÚLTIPLES formas de ordenar usando Comparator:
 * 
 * Comparator.comparing() crea un Comparator a partir de una Function
 * (normalmente un method reference).
 * .reversed() invierte el orden.
 * .thenComparing() encadena criterios de desempate.
 * 
 * Los Comparator se pueden guardar en variables y reutilizar.
 */
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Ej04_Comparator_Multiples {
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
    
    public static void main(String[] args) {
        List<Persona> lista = Arrays.asList(
            new Persona("Carlos", 30, "87654321"),
            new Persona("Ana", 25, "12345678"),
            new Persona("Beatriz", 22, "11223344"),
            new Persona("David", 25, "44332211"),
            new Persona("Elena", 35, "99887766")
        );
        
        // 1. Por nombre (alfabético)
        List<Persona> copia1 = new java.util.ArrayList<>(lista);
        copia1.sort(Comparator.comparing(p -> p.nombre));
        System.out.println("Por nombre:");
        copia1.forEach(p -> System.out.println("  " + p));
        System.out.println();
        
        // 2. Por edad descendente
        List<Persona> copia2 = new java.util.ArrayList<>(lista);
        copia2.sort(Comparator.comparingInt((Persona p) -> p.edad).reversed());
        System.out.println("Por edad DESC:");
        copia2.forEach(p -> System.out.println("  " + p));
        System.out.println();
        
        // 3. Por edad ASC, luego nombre ASC
        List<Persona> copia3 = new java.util.ArrayList<>(lista);
        copia3.sort(Comparator.comparingInt((Persona p) -> p.edad)
                          .thenComparing(p -> p.nombre));
        System.out.println("Por edad ASC, luego nombre:");
        copia3.forEach(p -> System.out.println("  " + p));
        System.out.println();
        
        // 4. Con method references (más legible)
        List<Persona> copia4 = new java.util.ArrayList<>(lista);
        copia4.sort(Comparator.comparingInt((Persona p) -> p.edad)
                          .thenComparing(p -> p.nombre)
                          .reversed());
        System.out.println("Por edad DESC, luego nombre DESC:");
        copia4.forEach(p -> System.out.println("  " + p));
    }
}
