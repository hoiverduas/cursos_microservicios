import java.util.ArrayList;
import java.util.List;

public class Factura {

    private String numeroFactura;
    private String cliente;
    private List<Pagable> items = new ArrayList<Pagable>();

    public Factura(String numeroFactura, String cliente, List<Pagable> items) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.items = items;
    }

    public Factura(String numeroFactura, String cliente) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
    }

    public  void  agregarItem(Pagable item){
        items.add(item);
        System.out.println("Agregando Item" + item.descripcion());
    }

    public double calcularGrandTotal(){
        double grandTotal = (double) 0.0F;
        for (Pagable item : items) {
            grandTotal += item.calcularPagar();
        }

        return grandTotal;
    }


    public void imprimirFactura(){
        System.out.println("\n |--------------------------------------------------|");
        System.out.println("|             FACTURA                              |");
        System.out.println("|------------------------------------------------|");
        System.out.println("Numero Factura: " + this.numeroFactura);
        System.out.println("Cliente: " + this.cliente);
        for (Pagable item : items) {
            System.out.println("-" + item.descripcion() + "-" + item.calcularPagar());
        }

        System.out.println("Pago total: " + this.calcularGrandTotal());
    }

    public void serializarItem() {
        System.out.println("\nSerializando items de la factura....");

        for (Pagable item : items) {
            if (item instanceof Serializable) {
                System.out.println("- " + ((Serializable) item).serializar());
            }
        }
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<Pagable> getItems() {
        return items;
    }

    public void setItems(List<Pagable> items) {
        this.items = items;
    }
}
