import java.lang.management.MonitorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;


public class Ejercicios_Estructuras {

    public static void main(String[] args) {

        // 1. Crea un array con 5 valores e imprime su longitud.

        int [] enteros = new int[]{1,4,8,2};

        System.out.println("El tamaño del vector de enteros es: "+Arrays.stream(enteros).count());


        // 2. Modifica cada uno de los valores del array e imprime el valor del indice antes y despues de modificarlo

        for(int i = 0; i<enteros.length; i++){
            enteros[i] = enteros[i]+5;
        }

        for(int i = 0; i<enteros.length; i++){
            System.out.println("El elemento de la posicion "+i+" tiene de valor: "+enteros[i]);
        }

        // 3. Crea un ArrayList vacio.

        var arrayl = new ArrayList<Integer>();

        if(arrayl.isEmpty()) System.out.println("El array esta vacio");


        // 4. Añade 4 valores al ArrayList y elimina uno a continuación

        arrayl.add(1);
        arrayl.add(2);
        arrayl.add(3);
        arrayl.add(4);
        arrayl.remove(3);

        // 5. Crea un HashSet con 2 valores diferentes.

        var miConjunto = new HashSet<Integer>();

        miConjunto.add(4);
        miConjunto.add(2);

        // 6. Añade un nuevo valor repetido y otro sin repetir al hashSet

        miConjunto.add(2);
        miConjunto.add(1);



        // 7. Elinima uno de los elementos del HashSet

        miConjunto.remove(2);

        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de telefono, añade tres contactos.

        var miMapa = new HashMap<String,String>();

        miMapa.put("Diego","4357456857");
        miMapa.put("Lucía","4658976823");
        miMapa.put("Josel","5974581234");

        // 9. Modifica uno de los contactos y elimina otro

        miMapa.remove("Lucia");
        miMapa.replace("Marco","4357456857");

        // 10. Dado un Array, transformalo en un ArrayList, a continuacion en un HashSet y despues en un HashMap con clave y valor iguales.

        int[] miArray = {1,7,83,2};

        var nuevoArray = new ArrayList<>(Arrays.asList(miArray));

        var nuevoConjunto = new HashSet<>(Arrays.asList(miArray));

        var nuevoMapa = new HashMap<Integer,Integer>();

        for(Integer elem : miArray){
            nuevoMapa.put(elem,elem);
        }

        int a = 0;












    }
}
