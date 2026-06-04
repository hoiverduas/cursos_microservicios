//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Ejercicio 4: Factura con Polimorfismo y Serialización\n");

        Producto laptop = new Producto("Laptop", 1200.00F, 2);
        Producto teclado = new Producto("Teclado", 1500.00F, 4);
        Producto monitor = new Producto("Monitor", 5200.00F, 2);

        Servicio soporte = new Servicio("Soporte Técnico", 300.00F, 5);
        Servicio desarrollo = new Servicio("Desarrollo de Software", 500.00F, 10);

        Factura factura = new Factura("F001", "Juan Perez");

        factura.agregarItem(laptop);
        factura.agregarItem(teclado);
        factura.agregarItem(monitor);
        factura.agregarItem(soporte);
        factura.agregarItem(desarrollo);

        factura.imprimirFactura();
        factura.serializarItem();

        Pagable[] elementos = new Pagable[]{laptop, teclado, monitor, soporte, desarrollo};

        for (Pagable elemento : elementos) {
            System.out.println("\nDescripción: " + elemento.descripcion());
            System.out.println("Pago a realizar: $" + elemento.calcularPagar());
        }
    }



}