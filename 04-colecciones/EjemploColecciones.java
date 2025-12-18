import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

/**
 * Ejemplos de colecciones en Java
 * ArrayList, HashMap, HashSet, LinkedList
 */
public class EjemploColecciones {
    public static void main(String[] args) {
        // ArrayList - Lista dinámica
        System.out.println("=== ArrayList ===");
        ArrayList<String> lista = new ArrayList<>();
        
        // Agregar elementos
        lista.add("Java");
        lista.add("Python");
        lista.add("JavaScript");
        lista.add("C++");
        
        System.out.println("Lista: " + lista);
        System.out.println("Tamaño: " + lista.size());
        System.out.println("Primer elemento: " + lista.get(0));
        
        // Modificar elemento
        lista.set(1, "Ruby");
        System.out.println("Después de modificar: " + lista);
        
        // Eliminar elemento
        lista.remove("C++");
        System.out.println("Después de eliminar C++: " + lista);
        
        // Verificar si contiene un elemento
        System.out.println("¿Contiene Java? " + lista.contains("Java"));
        
        // Recorrer ArrayList
        System.out.println("Recorriendo ArrayList:");
        for (String lenguaje : lista) {
            System.out.println("- " + lenguaje);
        }
        
        // HashMap - Mapa clave-valor
        System.out.println("\n=== HashMap ===");
        HashMap<String, Integer> edades = new HashMap<>();
        
        // Agregar pares clave-valor
        edades.put("Ana", 25);
        edades.put("Carlos", 30);
        edades.put("María", 28);
        edades.put("Pedro", 35);
        
        System.out.println("HashMap: " + edades);
        System.out.println("Edad de Ana: " + edades.get("Ana"));
        
        // Verificar si existe una clave
        System.out.println("¿Existe María? " + edades.containsKey("María"));
        
        // Recorrer HashMap
        System.out.println("Recorriendo HashMap:");
        for (String nombre : edades.keySet()) {
            System.out.println(nombre + " tiene " + edades.get(nombre) + " años");
        }
        
        // Eliminar un elemento
        edades.remove("Pedro");
        System.out.println("Después de eliminar a Pedro: " + edades);
        
        // HashSet - Conjunto sin duplicados
        System.out.println("\n=== HashSet ===");
        HashSet<String> conjunto = new HashSet<>();
        
        conjunto.add("Rojo");
        conjunto.add("Verde");
        conjunto.add("Azul");
        conjunto.add("Rojo");  // Este no se agregará (duplicado)
        
        System.out.println("HashSet: " + conjunto);
        System.out.println("Tamaño: " + conjunto.size());
        
        // Verificar si contiene un elemento
        System.out.println("¿Contiene Verde? " + conjunto.contains("Verde"));
        
        // Recorrer HashSet
        System.out.println("Colores en el conjunto:");
        for (String color : conjunto) {
            System.out.println("- " + color);
        }
        
        // LinkedList - Lista enlazada
        System.out.println("\n=== LinkedList ===");
        LinkedList<Integer> numeros = new LinkedList<>();
        
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        
        // Agregar al inicio y al final
        numeros.addFirst(5);
        numeros.addLast(40);
        
        System.out.println("LinkedList: " + numeros);
        System.out.println("Primer elemento: " + numeros.getFirst());
        System.out.println("Último elemento: " + numeros.getLast());
        
        // Eliminar primer y último elemento
        numeros.removeFirst();
        numeros.removeLast();
        
        System.out.println("Después de eliminar primero y último: " + numeros);
    }
}
