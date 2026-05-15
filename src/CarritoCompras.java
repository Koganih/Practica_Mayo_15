import java.util.*;

public class CarritoCompras {
    public static void main(String[] args) {

        List<String> carrito = new ArrayList<>();

        // Agregar productos (duplicados permitidos)
        carrito.add("Leche");
        carrito.add("Pan");
        carrito.add("Leche"); // Duplicado permitido
        carrito.add("Huevos");

        System.out.println("Carrito: " + carrito);
        System.out.println("Primer producto: " + carrito.get(0));
        System.out.println("Total productos: " + carrito.size());
    }
}
