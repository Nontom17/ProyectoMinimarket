public class Main {
    public static void main(String[] args) {

        //Objetos tipo producto
        Producto p1 = new Producto("Bebida 3 Litros",2500.0,7);
        Producto p2 = new Producto("Bolsa de pan rallado",1300.0,4);
        Producto p3 = new Producto("Pie de limon",1000.0,5);
        Producto p4 = new Producto("Yogurt",600.0,10);

        //Objeto tipo compra
        compra compra1 = new compra("Juanin");


        compra1.agregarproducto(p1);
        compra1.agregarproducto(p3);
        compra1.mostrarcompra();
        System.out.println("\nTotal a pagar: $"+compra1.calculartotal());

        p4.mostrarinfo();




    }
}