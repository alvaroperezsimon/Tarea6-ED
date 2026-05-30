package ClaseTarea6;
 
public class Tarea6EDClase {

    public static void main(String[] args) {
        Tarea6EDClase miCarrito = new Tarea6EDClase();

        miCarrito.aplicarDescuento(100, 5);
    }

    public void aplicarDescuento(double precioProducto, int numProductos) {
        double total;
        if (numProductos > 3) {
            precioProducto -= 5;
        }
        if (numProductos != 0) {
            total = precioProducto * DESCUENTO_GRANDE;
            total(total);
        } else {
            total = precioProducto * DESCUENTO_PEQUENIO;
            total(total);
        }

    }
    public static final double DESCUENTO_PEQUENIO = 0.95;
    public static final double DESCUENTO_GRANDE = 0.8;

    public void total(double total) {
        System.out.println("El total a pagar es:" + total);
        System.out.println("Enviado");
    }

}
