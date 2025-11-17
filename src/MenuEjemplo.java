import java.util.Scanner;

public class MenuEjemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Opción 1");
            System.out.println("2. Opción 2");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            String linea = sc.nextLine();

            try {
                int opcion = Integer.parseInt(linea);
                switch (opcion) {
                    case 1:
                        System.out.println("Ejecutando opción 1...");
                        break;
                    case 2:
                        System.out.println("Ejecutando opción 2...");
                        break;
                    case 3:
                        salir = true;
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida. Seleccione 1, 2 ó 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: debe ingresar un número (1-3).");
            }
        }

        sc.close();
    }
}
