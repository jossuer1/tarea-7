//        EJERCICIO 1 Escribe un programa que pida al usuario el precio de un producto.
//        Si el usuario ingresa letras o un valor incorrecto, el programa debe mostrar
//        un mensaje de error usando try–catch.
//        Si el valor es correcto, muestra el precio + IVA (15%).
//        1.	con try–catch

import java.util.Scanner;
public class ejercicio1 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.printf("Ingrese el valor de un producto: ");
            double precio = input.nextDouble();
            if (precio < 0){
                System.out.println("Error: el precio no puede ser negativo.");
            } else {
                double iva = precio * 0.15;
                double total = precio + iva;

                System.out.println("Precio ingresado: " + precio);
                System.out.println("IVA (15%): " + iva);
                System.out.println("Total con IVA: " + total);
            }
        }catch (Exception e) {
            System.out.printf("No se aceptan LETRAS solo numeros :3");
        }
    }
}
