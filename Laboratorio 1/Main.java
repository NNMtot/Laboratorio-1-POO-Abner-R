import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = null;

        try {
            scanner = new Scanner(System.in);

            System.out.println("=== Registro de Producto Alimenticio ===");

            System.out.print("Ingrese el código del producto: ");
            String codigo = scanner.nextLine(); 

            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese el precio del producto: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); 

            System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
            String fechaCaducidad = scanner.nextLine();

            if (precio < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo.");
            }

            ProductoAlimenticio producto = new ProductoAlimenticio(codigo, nombre, precio, fechaCaducidad);

            producto.verificarFecha();

            System.out.println("\n=== Producto registrado correctamente ===");
            System.out.println("Código: " + producto.getCodigo());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Precio: " + producto.getPrecio());
            System.out.println("Fecha de caducidad: " + producto.getFechaCaducidad());

        } catch (InventarioException e) {
            System.out.println(" Error de negocio: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(" Error de validación: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println(" Error de entrada: Ingrese un número válido para el precio.");
        } catch (Exception e) {
            System.out.println(" Error inesperado: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }

        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
    }
}
