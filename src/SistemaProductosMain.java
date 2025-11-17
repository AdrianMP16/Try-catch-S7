import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaProductosMain {
    private static List<Producto> lista = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            String opcion = sc.nextLine();

            try {
                switch (opcion) {
                    case "1":
                        registrarProducto(sc);
                        break;
                    case "2":
                        mostrarProductos();
                        break;
                    case "3":
                        try {
                            double promedio = calcularPromedioPreciosFinales();
                            System.out.printf("Promedio de precios finales: %.2f%n", promedio);
                        } catch (DatosInvalidosException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    case "4":
                        System.out.println("Saliendo del sistema.");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Entrada inválida: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- SISTEMA PRODUCTOS ---");
        System.out.println("1. Registrar producto");
        System.out.println("2. Mostrar productos");
        System.out.println("3. Calcular promedio de precios finales");
        System.out.println("4. Salir");
    }

    private static void registrarProducto(Scanner sc) {
        System.out.print("Ingrese código: ");
        String codigo = sc.nextLine();

        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese precio base: ");
        String precioStr = sc.nextLine();

        System.out.println("Tipo: 1) Nacional  2) Importado");
        System.out.print("Seleccione tipo: ");
        String tipo = sc.nextLine();

        double precioBase = Double.parseDouble(precioStr); // NumberFormatException si inválido

        Producto producto;
        if ("1".equals(tipo)) {
            producto = new ProductoNacional(codigo, nombre, precioBase);
        } else if ("2".equals(tipo)) {
            producto = new ProductoImportado(codigo, nombre, precioBase);
        } else {
            throw new IllegalArgumentException("Tipo de producto inválido.");
        }

        lista.add(producto);
        System.out.println("Producto registrado correctamente.");
    }

    private static void mostrarProductos() {
        if (lista.isEmpty()) {
            System.out.println("La lista de productos está vacía.");
            return;
        }
        System.out.println("\n--- Productos registrados ---");
        for (Producto p : lista) {
            System.out.println(p);
        }
    }

    private static double calcularPromedioPreciosFinales() throws DatosInvalidosException {
        if (lista.isEmpty()) throw new DatosInvalidosException("Lista vacía. No se puede calcular promedio.");
        double suma = 0;
        for (Producto p : lista) suma += p.getPrecioFinal();
        return suma / lista.size();
    }
}
