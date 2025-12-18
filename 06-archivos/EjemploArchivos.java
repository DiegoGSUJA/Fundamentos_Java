import java.io.*;

/**
 * Ejemplos de lectura y escritura de archivos en Java
 */
public class EjemploArchivos {
    
    public static void main(String[] args) {
        System.out.println("=== Manejo de Archivos en Java ===\n");
        
        // Ejemplo 1: Escribir en un archivo
        System.out.println("--- Escribir en archivo ---");
        escribirArchivoSimple("ejemplo.txt");
        
        // Ejemplo 2: Leer un archivo
        System.out.println("\n--- Leer archivo ---");
        leerArchivoSimple("ejemplo.txt");
        
        // Ejemplo 3: Escribir con BufferedWriter
        System.out.println("\n--- Escribir con BufferedWriter ---");
        escribirConBuffer("datos.txt");
        
        // Ejemplo 4: Leer con BufferedReader
        System.out.println("\n--- Leer con BufferedReader ---");
        leerConBuffer("datos.txt");
        
        // Ejemplo 5: Verificar si un archivo existe
        System.out.println("\n--- Verificar existencia de archivo ---");
        verificarArchivo("ejemplo.txt");
        verificarArchivo("noexiste.txt");
    }
    
    // Escribir en un archivo de forma simple
    public static void escribirArchivoSimple(String nombreArchivo) {
        try {
            FileWriter escritor = new FileWriter(nombreArchivo);
            escritor.write("¡Hola desde Java!\n");
            escritor.write("Esta es la segunda línea.\n");
            escritor.write("Aprendiendo a escribir archivos.\n");
            escritor.close();
            System.out.println("Archivo '" + nombreArchivo + "' creado exitosamente");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
    
    // Leer un archivo de forma simple
    public static void leerArchivoSimple(String nombreArchivo) {
        try {
            FileReader lector = new FileReader(nombreArchivo);
            int caracter;
            System.out.println("Contenido del archivo:");
            while ((caracter = lector.read()) != -1) {
                System.out.print((char) caracter);
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    
    // Escribir con BufferedWriter (más eficiente)
    public static void escribirConBuffer(String nombreArchivo) {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(nombreArchivo));
            
            escritor.write("Línea 1: Datos del usuario");
            escritor.newLine();
            escritor.write("Línea 2: Nombre: Diego");
            escritor.newLine();
            escritor.write("Línea 3: Edad: 25");
            escritor.newLine();
            escritor.write("Línea 4: Ciudad: Madrid");
            escritor.newLine();
            
            escritor.close();
            System.out.println("Archivo '" + nombreArchivo + "' creado con BufferedWriter");
        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }
    
    // Leer con BufferedReader (más eficiente)
    public static void leerConBuffer(String nombreArchivo) {
        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
            String linea;
            
            System.out.println("Leyendo archivo línea por línea:");
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
    
    // Verificar si un archivo existe
    public static void verificarArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        
        if (archivo.exists()) {
            System.out.println("El archivo '" + nombreArchivo + "' existe");
            System.out.println("  Tamaño: " + archivo.length() + " bytes");
            System.out.println("  ¿Es archivo? " + archivo.isFile());
            System.out.println("  ¿Es directorio? " + archivo.isDirectory());
            System.out.println("  ¿Se puede leer? " + archivo.canRead());
            System.out.println("  ¿Se puede escribir? " + archivo.canWrite());
        } else {
            System.out.println("El archivo '" + nombreArchivo + "' no existe");
        }
    }
}
