import java.util.ArrayList;

public class compra {

    //Atributos
    private String nombreCliente;
    private ArrayList<Producto> Productos;

    //Constructor
    public compra(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.Productos = new ArrayList<>();
    }

    //metodo agregar producto
    public void agregarproducto(Producto producto){
    Productos.add(producto);
    }

    //Metodo mostrar compra
    public void mostrarcompra(){
        System.out.println("\nNombre Del Cliente: "+nombreCliente);
        System.out.println("--------------------------");
        System.out.println("\nProductos:");
        for(int i = 0; i<Productos.size();i++){
        Productos.get(i).mostrarinfo();
        }
    }

    //metodo calcular total
    public double calculartotal(){
        double total = 0;
        for(int i = 0; i<Productos.size();i++){
        total = total + Productos.get(i).getPrecio();
        }
        return total;
    }






}
