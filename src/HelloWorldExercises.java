//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;

public class HelloWorldExercises {
    public HelloWorldExercises() {
    }

    public static void main(String[] args) {
        String[] names = new String[]{"Diego", "Lucas", "Pablo"};
        System.out.println(names[1]);
        new ArrayList();
        ArrayList<Integer> number = new ArrayList();
        number.add(1);
        number.add(2);

        for(Integer integer : number) {
            System.out.println(integer);
        }

        System.out.println(number.contains(2));
        System.out.println(number.hashCode());
        int age = 190;
        boolean x = false;
        if (age < 200) {
            System.out.println(age);
            x = true;
        }

        System.out.println(x);
        HashSet<Integer> miConjunto = new HashSet();
        miConjunto.add(1);
        Optional var10000 = miConjunto.stream().findFirst();
        PrintStream var10001 = System.out;
        Objects.requireNonNull(var10001);
        var10000.ifPresent(var10001::println);
        HashMap<Integer, Integer> miMapa = new HashMap();
        miMapa.put(1, 2);
        System.out.println(miMapa.get(1));



    }
}
