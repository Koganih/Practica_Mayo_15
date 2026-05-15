package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
//Hecho por CESAR
public class Main {

    public static void main(String[] args) {

        System.out.println("        PROYECTO: ARRAYLIST Y SORT      ");

        System.out.println("EJERCICIO 1:");
        System.out.println("Ordenar números de menor a mayor.\n");

        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(45);
        numeros.add(12);
        numeros.add(78);
        numeros.add(3);
        numeros.add(29);

        System.out.println("Lista original:");
        System.out.println(numeros);

        Collections.sort(numeros);

        System.out.println("Lista ordenada de menor a mayor:");
        System.out.println(numeros);

        System.out.println("\n------------------------------------------\n");

        System.out.println("EJERCICIO 2:");
        System.out.println("Ordenar nombres alfabéticamente.\n");

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Marta");
        nombres.add("Beatriz");

        System.out.println("Lista original:");
        System.out.println(nombres);

        Collections.sort(nombres);

        System.out.println("Lista ordenada alfabéticamente:");
        System.out.println(nombres);

        System.out.println("\n------------------------------------------\n");

        System.out.println("EJERCICIO 3:");
        System.out.println("Ordenar números de mayor a menor.\n");

        ArrayList<Integer> numerosDesc = new ArrayList<>();

        numerosDesc.add(15);
        numerosDesc.add(80);
        numerosDesc.add(22);
        numerosDesc.add(5);
        numerosDesc.add(60);

        System.out.println("Lista original:");
        System.out.println(numerosDesc);

        Collections.sort(numerosDesc, Collections.reverseOrder());

        System.out.println("Lista ordenada de mayor a menor:");
        System.out.println(numerosDesc);
    }
}
