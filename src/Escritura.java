import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class Escritura {
    public void guardarProducto(List<Producto> producto, String archivo){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))){
            out.writeObject(producto);
            System.out.println("Guardando productos en la cesta");
        }catch(Exception e){
            System.out.println("Error al guardar el/los productos " + e.getMessage());
        }
    }
}
