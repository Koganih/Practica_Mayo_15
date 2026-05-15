import java.util.*;

public class ColoresUnicos {
    public static void main(String[] args) {

        Set<String> colores = new HashSet<>();

        // Agregar colores (duplicados ignorados)
        colores.add("Rojo");
        colores.add("Azul");
        colores.add("Verde");
        colores.add("Rojo"); // Duplicado, NO se agrega
        colores.add("Azul"); // Duplicado, NO se agrega

        System.out.println("Colores: " + colores);
        System.out.println("Total colores únicos: " + colores.size());
    }
}
