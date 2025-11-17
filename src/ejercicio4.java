import java.util.Scanner;

public class ejercicio4 {

    public static class PagoInvalidoException extends Exception {
        public PagoInvalidoException(String mensaje) {
            super(mensaje);
        }
    }

    public static void validarPago(double pago) throws PagoInvalidoException {

        if (pago < 0) {
            throw new PagoInvalidoException("El pago no puede ser negativo.");
        }
        if (pago == 0) {
            throw new PagoInvalidoException("El pago no puede ser igual a 0.");
        }
        if (pago > 5000) {
            throw new PagoInvalidoException("El pago no puede superar los $5000.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el monto del pago: ");
            double pago = sc.nextDouble();

            validarPago(pago);

            System.out.println("Pago aceptado correctamente.");

        } catch (PagoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }
    }
}
