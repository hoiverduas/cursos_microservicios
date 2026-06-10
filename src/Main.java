//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Factura factura = new Factura("F-001");

        factura.addItem(new Producto(
                "Laptop",999.99,1));
        factura.addItem(new Producto(
                "Mause",25.00,2));


        factura.addItem(new Servicio(
                "Soporte Tecnico",80.0,3));

        factura.imprimir();

    }



}