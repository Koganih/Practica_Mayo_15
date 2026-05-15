import java.util.*;

public class AgendaContactos {
    public static void main(String[] args) {

        Map<Integer, String> agenda = new HashMap<>();

        // Agregar contactos (clave → valor)
        agenda.put(1, "Carlos");
        agenda.put(2, "María");
        agenda.put(3, "Pedro");
        agenda.put(2, "Ana"); // Sobrescribe a María

        System.out.println("Agenda completa: " + agenda);
        System.out.println("Contacto 1: " + agenda.get(1));
        System.out.println("Contacto 2: " + agenda.get(2)); // Ana, no María
        System.out.println("Total contactos: " + agenda.size());
    }
}
