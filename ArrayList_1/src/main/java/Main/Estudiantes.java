package Main;

import java.util.ArrayList;

public class Estudiantes {
    public static void main(String[] args) {

        // Crear el ArrayList
        ArrayList<String> estudiantes = new ArrayList<>();

        // Agregar nombres
        estudiantes.add("Carlos");
        estudiantes.add("María");
        estudiantes.add("Pedro");
        estudiantes.add("Ana");

        // Mostrar lista original
        System.out.println("Lista original: " + estudiantes);

        // Eliminar un nombre
        estudiantes.remove("Pedro");

        // Mostrar lista actualizada
        System.out.println("Lista actualizada: " + estudiantes);
    }
}