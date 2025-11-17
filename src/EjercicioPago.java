import java.util.Scanner;

public class EjercicioPago {
    public static void validarPago(double monto) throws PagoInvalidoException {
        if (monto < 0) throw new PagoInvalidoException("Pago negativo no permitido.");
        if (monto == 0) throw new PagoInvalidoException("Pago igual a 0 no permitido.");
        if (monto > 5000) throw new PagoInvalidoException("Pago mayor a $5000 no permitido.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto del pago: ");
        String linea = sc.nextLine();

        try {
            double monto = Double.parseDouble(linea);
            validarPago(monto);
            System.out.println("Pago aceptado: " + monto);
        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese un número válido.");
        } catch (PagoInvalidoException e) {
            System.out.println("Pago inválido: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
