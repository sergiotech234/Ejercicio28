import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

public class Lectura {
    public List<Producto> leerProducto(String archivo) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            return (List<Producto>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer empleado" + e.getMessage());
            return null;
        }
    }
}
