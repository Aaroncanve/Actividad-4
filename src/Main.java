// Main.java
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String FILE = "contacts.csv";
        AddressBook ab = new AddressBook(FILE);

        try {
            ab.load();
            System.out.println("Agenda cargada desde " + FILE + "\n");
        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo: " + e.getMessage());
            return;
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=== MENU ===");
            System.out.println("1) list   - Mostrar contactos");
            System.out.println("2) create - Crear/actualizar contacto");
            System.out.println("3) delete - Eliminar contacto");
            System.out.println("4) save   - Guardar cambios");
            System.out.println("5) exit   - Salir");
            System.out.print("Opción: ");
            String opt = sc.nextLine().trim().toLowerCase();

            try {
                switch (opt) {
                    case "1":
                    case "list":
                        System.out.println(ab.list());
                        break;
                    case "2":
                    case "create": {
                        System.out.print("Número (llave): ");
                        String number = sc.nextLine().trim();
                        System.out.print("Nombre: ");
                        String name = sc.nextLine().trim();
                        if (number.isEmpty() || name.isEmpty()) {
                            System.out.println("Número y nombre no pueden estar vacíos.");
                            break;
                        }
                        boolean nuevo = ab.create(number, name);
                        System.out.println(nuevo ? "Contacto creado." : "Contacto actualizado.");
                        break;
                    }
                    case "3":
                    case "delete": {
                        System.out.print("Número a eliminar: ");
                        String number = sc.nextLine().trim();
                        System.out.println(ab.delete(number) ? "Contacto eliminado." : "No existe ese número.");
                        break;
                    }
                    case "4":
                    case "save":
                        ab.save();
                        System.out.println("Cambios guardados en " + FILE + ".");
                        break;
                    case "5":
                    case "exit":
                        // guarda al salir por seguridad
                        ab.save();
                        System.out.println("Guardado. ¡Adiós!");
                        return;
                    default:
                        System.out.println("Opción no válida.\n");
                }
            } catch (IOException ex) {
                System.out.println("Error de E/S: " + ex.getMessage());
            }
        }
    }
}
