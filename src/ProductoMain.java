import java.util.ArrayList;
import java.util.Scanner;

public class ProductoMain {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Producto> productos = new ArrayList<>();

        int op=0;

        do {
            System.out.println("\nIngresar Productos");
            System.out.println("1. Registrar Productos");
            System.out.println("2. Mostrar Productos");
            System.out.println("3. Calcular Productos");
            System.out.println("4. SALIR");
            System.out.print("Seleccione una opcion: ");

            try {
                op = Integer.parseInt(input.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Solo se permite números");
                continue;
            }

            switch (op) {

                case 1:
                    System.out.println("\nRegistrar Producto");

                    System.out.print("Registrar Codigo: ");
                    String codigo = input.nextLine();

                    System.out.print("Registrar Nombre: ");
                    String nombre = input.nextLine();

                    double precio = 0;
                    boolean precioValido = false;

                    while (!precioValido) {
                        System.out.print("Precio: ");
                        try {
                            precio = Double.parseDouble(input.nextLine());
                            precioValido = true;
                        } catch (Exception e) {
                            System.out.println("Error: Ingrese un número válido.");
                        }
                    }

                    System.out.println("Tipo de producto:");
                    System.out.println("1. Nacional (IVA 12%)");
                    System.out.println("2. Importado (IVA 5%)");

                    int tipo = 0;
                    boolean tipoValido = false;

                    while (!tipoValido) {
                        System.out.print("Seleccione: ");
                        try {
                            tipo = Integer.parseInt(input.nextLine());
                            if (tipo == 1 || tipo == 2) {
                                tipoValido = true;
                            } else {
                                System.out.println("Error: Solo 1 o 2.");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: Ingrese un número (1 o 2).");
                        }
                    }

                    Producto nuevo;

                    if (tipo == 1) {
                        nuevo = new ProductoNacional(codigo, nombre, precio);
                    } else {
                        nuevo = new ProductoImportado(codigo, nombre, precio);
                    }

                    productos.add(nuevo);
                    System.out.println("Producto registrado.");
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");

                    if (productos.isEmpty()) {
                        System.out.println("No hay productos.");
                    } else {
                        for (Producto prod : productos) {
                            System.out.println(
                                    "Código: " + prod.getCodigo() +
                                            " | Nombre: " + prod.getNombre() +
                                            " | Precio: " + prod.getPrecio()
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- TOTAL CON IVA ---");

                    if (productos.isEmpty()) {
                        System.out.println("No hay productos.");
                    } else {
                        for (Producto prod : productos) {
                            try {
                                if (prod instanceof ProductoNacional) {
                                    System.out.println(prod.getNombre() + " → $" + ((ProductoNacional) prod).calcularPrecioFinal());
                                } else if (prod instanceof ProductoImportado) {
                                    System.out.println(prod.getNombre() + " → $" + ((ProductoImportado) prod).calcularPrecioFinal());
                                }
                            } catch (Exception e) {
                                System.out.println("Error al calcular el total de un producto.");
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (op != 4);
    }
}
