import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        List<Producto> productos = new ArrayList<>();

        System.out.println("¿Cuántos productos desea registrar?");
        int cantidadProductos = teclado.nextInt();
        teclado.nextLine();

        for (int i = 0; i < cantidadProductos; i++) {

            System.out.println("\nProducto #" + (i + 1));

            System.out.println("Nombre del producto: ");
            String nombre = teclado.nextLine();

            System.out.println("Cantidad: ");
            int cantidad = teclado.nextInt();

            System.out.println("Precio: ");
            double precio = teclado.nextDouble();
            teclado.nextLine();

            Producto producto = new Producto(nombre, precio,cantidad);
            productos.add(producto);
        }

        Escritura archivo = new Escritura();
        Lectura lectura = new Lectura();

        String nombreArchivo = "productos.dat";

        archivo.guardarProducto(productos, nombreArchivo);

        List<Producto> productosLeidos = lectura.leerProducto(nombreArchivo);

        System.out.println("\nLista de productos leídos:");

        if (productosLeidos != null) {
            for (Producto producto : productosLeidos) {
                System.out.println(producto);
            }
        }
    }
}