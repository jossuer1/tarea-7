//EJERCICIO 3 — Uso de IllegalArgumentException (validaciones simples)
//Crea una clase Estudiante que valide:
//• nombre vacío → lanzar IllegalArgumentException
//• edad menor a 0 o mayor a 120 → lanzar IllegalArgumentException
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Estudiante {
    private String nombre;
    private int edad;

    public Estudiante(String nombre, int edad){
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (edad < 0 || edad > 120){
            throw new IllegalArgumentException("La edad debe estar entre 0 y 120");
        }
        this.nombre = nombre;
        this.edad = edad;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nombre = "";
        int edad = 0;

        try {
            System.out.print("Ingrese un nombre: ");
            nombre = input.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        try {
            System.out.print("Ingrese la edad: ");
            edad = input.nextInt();   // este lanza InputMismatchException
            input.nextLine();
        } catch (InputMismatchException e) {   // ✔️ LA EXCEPCIÓN CORRECTA
            System.out.println("Error: La edad debe ser un número.");
            return;
        }

        try {
            Estudiante e = new Estudiante(nombre, edad);
            System.out.println("Estudiante creado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
