/**
 * Ejemplos de operadores en Java
 */
public class Operadores {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        
        System.out.println("=== Operadores Aritméticos ===");
        System.out.println("a + b = " + (a + b));    // Suma
        System.out.println("a - b = " + (a - b));    // Resta
        System.out.println("a * b = " + (a * b));    // Multiplicación
        System.out.println("a / b = " + (a / b));    // División
        System.out.println("a % b = " + (a % b));    // Módulo (resto)
        
        System.out.println("\n=== Operadores de Comparación ===");
        System.out.println("a == b: " + (a == b));   // Igual a
        System.out.println("a != b: " + (a != b));   // Diferente de
        System.out.println("a > b: " + (a > b));     // Mayor que
        System.out.println("a < b: " + (a < b));     // Menor que
        System.out.println("a >= b: " + (a >= b));   // Mayor o igual que
        System.out.println("a <= b: " + (a <= b));   // Menor o igual que
        
        System.out.println("\n=== Operadores Lógicos ===");
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y));   // AND lógico
        System.out.println("x || y: " + (x || y));   // OR lógico
        System.out.println("!x: " + (!x));           // NOT lógico
        
        System.out.println("\n=== Operadores de Incremento/Decremento ===");
        int contador = 5;
        System.out.println("Contador inicial: " + contador);
        System.out.println("contador++: " + contador++);  // Post-incremento
        System.out.println("Después: " + contador);
        System.out.println("++contador: " + ++contador);  // Pre-incremento
        System.out.println("contador--: " + contador--);  // Post-decremento
        System.out.println("--contador: " + --contador);  // Pre-decremento
    }
}
