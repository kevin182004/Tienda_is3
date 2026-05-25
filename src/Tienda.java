import java.util.InputMismatchException; // Permite capturar errores cuando se ingresan datos de tipo incorrecto
import java.util.Scanner; // Permite leer datos desde el teclado

public class Tienda {

    public static void main(String[] args) {

        // Se crea un objeto Scanner para capturar la entrada del usuario
        Scanner sc = new Scanner(System.in);

        try {

            // Solicita el nombre del producto
            System.out.println("Ingrese nombre del producto:");
            String producto = sc.nextLine();

            // Solicita el precio del producto
            System.out.println("Ingrese precio:");
            double precio = sc.nextDouble();

            // Valida que el precio sea mayor que cero
            if (precio <= 0) {
                System.out.println("Error: el precio debe ser mayor que cero.");
                return; // Finaliza la ejecución del programa
            }

            // Solicita la cantidad del producto
            System.out.println("Ingrese cantidad:");
            int cantidad = sc.nextInt();

            // Valida que la cantidad sea mayor que cero
            if (cantidad <= 0) {
                System.out.println("Error: la cantidad debe ser mayor que cero.");
                return; // Finaliza la ejecución del programa
            }

            // Calcula el valor total de la compra
            double total = precio * cantidad;

            // Muestra los resultados al usuario
            System.out.println("Producto: " + producto);
            System.out.println("Total: " + total);

        } catch (InputMismatchException e) {

            // Se ejecuta cuando el usuario ingresa letras en lugar de números
            System.out.println("Error: ingresó letras en vez de números.");

        } catch (Exception e) {

            // Captura cualquier otro error inesperado
            System.out.println("Error inesperado.");

        }
    }
}