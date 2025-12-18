/**
 * Ejemplos de bucles en Java
 */
public class Bucles {
    public static void main(String[] args) {
        // Bucle for
        System.out.println("=== Bucle for ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteración " + i);
        }
        
        // Bucle while
        System.out.println("\n=== Bucle while ===");
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;
        }
        
        // Bucle do-while
        System.out.println("\n=== Bucle do-while ===");
        int numero = 1;
        do {
            System.out.println("Número: " + numero);
            numero++;
        } while (numero <= 5);
        
        // Bucle for-each (enhanced for)
        System.out.println("\n=== Bucle for-each ===");
        String[] frutas = {"Manzana", "Banana", "Naranja", "Uva"};
        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }
        
        // Break y Continue
        System.out.println("\n=== Break ===");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                break;  // Sale del bucle cuando i es 6
            }
            System.out.println("i = " + i);
        }
        
        System.out.println("\n=== Continue ===");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Salta los números pares
            }
            System.out.println("Número impar: " + i);
        }
        
        // Bucles anidados
        System.out.println("\n=== Bucles Anidados ===");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i + "x" + j + "=" + (i*j) + "  ");
            }
            System.out.println();
        }
    }
}
