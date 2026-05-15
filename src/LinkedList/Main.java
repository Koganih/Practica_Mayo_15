package LinkedList;

import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {
        System.out.println("        Proyecto: LinkedListEjercicios");


        System.out.println("EJERCICIO 1: Crear un LinkedList de números enteros y mostrar todos los elementos.");

        LinkedList<Integer> numeros = new LinkedList<>();
        numeros.add(10);
        numeros.add(25);
        numeros.add(40);
        numeros.add(55);
        numeros.add(70);

        System.out.println("Elementos de la lista:");
        for (Integer numero : numeros) {
            System.out.println("- " + numero);
        }

        System.out.println("EJERCICIO 2: Crear un LinkedList de nombres y agregar un nombre al inicio y otro al final.\n");


        LinkedList<String> nombres = new LinkedList<>();
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Luis");

        String nombreInicio = "Sofia";
        String nombreFinal = "Marta";

        nombres.addFirst(nombreInicio);
        nombres.addLast(nombreFinal);

        System.out.println("Nombre agregado al inicio: " + nombreInicio);
        System.out.println("Nombre agregado al final: " + nombreFinal);
        System.out.println("Lista completa de nombres:");
        for (String nombre : nombres) {
            System.out.println("- " + nombre);
        }

        System.out.println("EJERCICIO 3: Crear un LinkedList de productos y eliminar un producto específico. ");

        LinkedList<String> productos = new LinkedList<>();
        productos.add("Laptop");
        productos.add("Mouse");
        productos.add("Teclado");
        productos.add("Monitor");

        String productoEliminado = "Teclado";

        System.out.println("Lista de productos antes de eliminar:");
        for (String producto : productos) {
            System.out.println("- " + producto);
        }

        productos.remove(productoEliminado);

        System.out.println("Producto eliminado: " + productoEliminado);
        System.out.println("Lista de productos despues de eliminar:");
        for (String producto : productos) {
            System.out.println("- " + producto);
        }
    }
}
