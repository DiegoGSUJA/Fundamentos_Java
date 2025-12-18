/**
 * Ejemplos de Arrays en Java
 */
public class EjemploArrays {
    public static void main(String[] args) {
        System.out.println("=== Arrays en Java ===\n");
        
        // Declaración e inicialización de arrays
        System.out.println("--- Declaración e Inicialización ---");
        
        // Forma 1: Declarar y crear
        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;
        
        // Forma 2: Declarar e inicializar con valores
        String[] frutas = {"Manzana", "Banana", "Naranja", "Uva", "Pera"};
        
        // Forma 3: Otra sintaxis
        double[] precios = {19.99, 29.99, 39.99, 49.99};
        
        // Acceder a elementos del array
        System.out.println("\n--- Acceso a Elementos ---");
        System.out.println("Primer número: " + numeros[0]);
        System.out.println("Primera fruta: " + frutas[0]);
        System.out.println("Primer precio: " + precios[0]);
        
        // Longitud del array
        System.out.println("\n--- Longitud del Array ---");
        System.out.println("Longitud de numeros: " + numeros.length);
        System.out.println("Longitud de frutas: " + frutas.length);
        
        // Recorrer arrays con for
        System.out.println("\n--- Recorrer con for ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("numeros[" + i + "] = " + numeros[i]);
        }
        
        // Recorrer arrays con for-each
        System.out.println("\n--- Recorrer con for-each ---");
        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }
        
        // Arrays multidimensionales
        System.out.println("\n--- Arrays Multidimensionales ---");
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Matriz 3x3:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        // Operaciones comunes con arrays
        System.out.println("\n--- Operaciones Comunes ---");
        
        // Encontrar el máximo
        int max = numeros[0];
        for (int num : numeros) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Número máximo: " + max);
        
        // Calcular la suma
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        System.out.println("Suma de números: " + suma);
        
        // Calcular el promedio
        double promedio = (double) suma / numeros.length;
        System.out.println("Promedio: " + promedio);
    }
}
