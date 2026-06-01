public class Producto {

    //Atributos
    private String nombre;
    private double precio;
    private int stock;

    //contructor vacio
    public Producto() {
    }

    //Constructor con todos los atributos
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    //Metodo mostrarinfo
    public void mostrarinfo(){
        System.out.println("\nNombre del producto: "+nombre);
        System.out.println("\nPrecio: $"+precio);
        System.out.println("\nStock: "+stock);
        System.out.println("==================================");
    }

}
